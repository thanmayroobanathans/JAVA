import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * JAVA Arena judge.
 *
 * One file, two jobs:
 *   1. In the browser (inside CheerpJ) the website calls it in "web" mode.
 *   2. On your laptop you can run it yourself in "cli" mode:
 *
 *        java judge/Harness.java cli P01            (judges solutions/P01/Main.java)
 *        java judge/Harness.java cli P01 MyMain.java
 *
 * It compiles Main.java, then runs it once per test case with a fresh class loader
 * (so static fields and static Scanners start clean), feeding the .in file to
 * System.in and capturing System.out.
 *
 * Written in Java 8 style on purpose: the in-browser compiler is javac 8.
 */
public class Harness {

    static final PrintStream REAL_OUT = System.out;
    static final PrintStream REAL_ERR = System.err;
    static final InputStream REAL_IN = System.in;

    static class Result {
        String status;      // OK, RE, TLE
        long millis;
        String out = "";
        String err = "";
    }

    public static void main(String[] args) throws Exception {
        if (args.length >= 1 && args[0].equals("web")) {
            web(args[1], args[2], Integer.parseInt(args[3]), Long.parseLong(args[4]));
        } else if (args.length >= 2 && args[0].equals("cli")) {
            int code = cli(args[1], args.length > 2 ? args[2] : null);
            System.exit(code);
        } else {
            REAL_OUT.println("Usage: java judge/Harness.java cli <ProblemId> [path/to/Main.java]");
            REAL_OUT.println("Example: java judge/Harness.java cli P01 workspace/P01/Main.java");
        }
    }

    // ------------------------------------------------------------------ web mode
    static void web(String srcDir, String workDir, int n, long timeout) throws Exception {
        File work = new File(workDir);
        File classes = new File(work, "classes");
        classes.mkdirs();
        StringBuilder rep = new StringBuilder();
        String compileMsg = compile(new File(srcDir, "Main.java"), classes);
        if (compileMsg != null) {
            rep.append("COMPILE ERROR ").append(b64(compileMsg)).append('\n');
        } else {
            rep.append("COMPILE OK -\n");
            for (int i = 0; i < n; i++) {
                byte[] in = readAll(new File(srcDir, i + ".in"));
                Result r = runOnce(classes, in, timeout);
                rep.append("CASE ").append(i).append(' ').append(r.status).append(' ')
                   .append(r.millis).append(' ').append(b64(r.out)).append(' ')
                   .append(b64(r.err)).append('\n');
                if (r.status.equals("TLE")) break; // a stuck thread would slow every later case
            }
        }
        Writer w = new OutputStreamWriter(new FileOutputStream(new File(work, "report.txt")), StandardCharsets.UTF_8);
        w.write(rep.toString());
        w.close();
    }

    // ------------------------------------------------------------------ cli mode
    static int cli(String id, String mainPath) throws Exception {
        File root = findRoot();
        File testsDir = null;
        File[] dirs = new File(root, "tests").listFiles();
        if (dirs != null) for (File d : dirs) if (d.getName().equalsIgnoreCase(id) || d.getName().toUpperCase().startsWith(id.toUpperCase() + "-")) testsDir = d;
        if (testsDir == null) { REAL_OUT.println("No tests found for " + id + " under " + new File(root, "tests")); return 2; }
        File src = mainPath != null ? new File(mainPath) : new File(new File(root, "workspace/" + testsDir.getName()), "Main.java");
        if (!src.exists()) { REAL_OUT.println("Can't find " + src + ". Copy the starter from problems/" + testsDir.getName() + "/Main.java and solve it there."); return 2; }

        File classes = new File(System.getProperty("java.io.tmpdir"), "javaarena-" + System.nanoTime());
        classes.mkdirs();
        REAL_OUT.println("Judging " + src + " against " + testsDir.getName());
        String msg = compile(src, classes);
        if (msg != null) { REAL_OUT.println("\u001B[33mCompile Error\u001B[0m\n" + msg); return 1; }

        int count = 0; while (new File(testsDir, (count + 1) + ".in").exists()) count++;
        int passed = 0; long worst = 0;
        for (int i = 1; i <= count; i++) {
            byte[] in = readAll(new File(testsDir, i + ".in"));
            String expected = new String(readAll(new File(testsDir, i + ".out")), StandardCharsets.UTF_8);
            Result r = runOnce(classes, in, 5000);
            worst = Math.max(worst, r.millis);
            String verdict;
            if (r.status.equals("TLE")) verdict = "Time Limit Exceeded";
            else if (r.status.equals("RE")) verdict = "Runtime Error";
            else verdict = same(r.out, expected) ? "OK" : "Wrong Answer";
            if (verdict.equals("OK")) { passed++; continue; }
            REAL_OUT.println("\u001B[31m" + verdict + "\u001B[0m on test " + i + "/" + count);
            REAL_OUT.println("---- input ----\n" + new String(in, StandardCharsets.UTF_8).trim());
            REAL_OUT.println("---- expected ----\n" + norm(expected));
            REAL_OUT.println("---- your output ----\n" + norm(r.out));
            if (!r.err.isEmpty()) REAL_OUT.println("---- stderr ----\n" + r.err.trim());
            return 1;
        }
        REAL_OUT.println("\u001B[32mAccepted\u001B[0m  " + passed + "/" + count + " tests passed, slowest " + worst + " ms");
        return 0;
    }

    static File findRoot() {
        File f = new File(".").getAbsoluteFile();
        while (f != null) { if (new File(f, "tests").isDirectory()) return f; f = f.getParentFile(); }
        return new File(".");
    }

    // ------------------------------------------------------------------ shared
    /** Returns null on success, or the compiler's messages. */
    static String compile(File src, File classesDir) throws Exception {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        Class<?> javac = Class.forName("com.sun.tools.javac.Main");
        Method m = javac.getMethod("compile", String[].class, PrintWriter.class);
        int rc = (Integer) m.invoke(null, (Object) new String[]{
                "-d", classesDir.getPath(), "-encoding", "UTF-8", "-nowarn", "-g", src.getPath()}, pw);
        pw.flush();
        if (rc == 0) return null;
        String s = sw.toString().replace(src.getPath(), "Main.java");
        return s.isEmpty() ? "Compilation failed (exit code " + rc + ")" : s;
    }

    static Result runOnce(File classesDir, byte[] input, long timeout) throws Exception {
        final ByteArrayOutputStream out = new ByteArrayOutputStream();
        final ByteArrayOutputStream err = new ByteArrayOutputStream();
        PrintStream pOut = new PrintStream(out, true, "UTF-8");
        PrintStream pErr = new PrintStream(err, true, "UTF-8");
        final URLClassLoader loader = new URLClassLoader(new URL[]{classesDir.toURI().toURL()},
                ClassLoader.getSystemClassLoader().getParent());
        final ThreadGroup group = new ThreadGroup("submission");
        final Throwable[] crash = new Throwable[1];
        Result r = new Result();

        System.setIn(new ByteArrayInputStream(input));
        System.setOut(pOut);
        System.setErr(pErr);
        long start = System.currentTimeMillis();
        try {
            Thread t = new Thread(group, new Runnable() {
                public void run() {
                    try {
                        Class<?> c = loader.loadClass("Main");
                        Method main = c.getMethod("main", String[].class);
                        main.invoke(null, (Object) new String[0]);
                    } catch (InvocationTargetException e) {
                        crash[0] = e.getCause();
                    } catch (ClassNotFoundException e) {
                        crash[0] = new RuntimeException("No class named Main. Keep 'public class Main' with a main method.");
                    } catch (NoSuchMethodException e) {
                        crash[0] = new RuntimeException("Main has no 'public static void main(String[] args)' method.");
                    } catch (Throwable e) {
                        crash[0] = e;
                    }
                }
            }, "main");
            t.start();
            t.join(timeout);
            // also wait for threads the program started itself (producer/consumer etc.)
            while (group.activeCount() > 0 && System.currentTimeMillis() - start < timeout) Thread.sleep(2);
            r.millis = System.currentTimeMillis() - start;
            if (group.activeCount() > 0) {
                r.status = "TLE";
                Thread[] ts = new Thread[group.activeCount() + 8];
                int k = group.enumerate(ts);
                for (int i = 0; i < k; i++) {
                    try { ts[i].interrupt(); ts[i].stop(); } catch (Throwable ignore) { }
                }
            } else if (crash[0] != null) {
                r.status = "RE";
                pErr.println(describe(crash[0]));
            } else {
                r.status = "OK";
            }
        } finally {
            pOut.flush(); pErr.flush();
            System.setOut(REAL_OUT);
            System.setErr(REAL_ERR);
            System.setIn(REAL_IN);
        }
        r.out = new String(out.toByteArray(), StandardCharsets.UTF_8);
        r.err = new String(err.toByteArray(), StandardCharsets.UTF_8);
        return r;
    }

    static String describe(Throwable t) {
        StringBuilder sb = new StringBuilder("Exception in thread \"main\" ").append(t);
        for (StackTraceElement e : t.getStackTrace()) {
            String c = e.getClassName();
            if (c.startsWith("sun.reflect") || c.startsWith("jdk.internal") || c.startsWith("java.lang.reflect") || c.startsWith("Harness")
                    || c.equals("java.lang.Thread")) continue;
            sb.append("\n\tat ").append(e);
        }
        return sb.toString();
    }

    static boolean same(String a, String b) { return norm(a).equals(norm(b)); }

    /** Ignore trailing spaces on each line and blank lines at the end, like most online judges. */
    static String norm(String s) {
        String[] lines = s.replace("\r\n", "\n").replace('\r', '\n').split("\n", -1);
        StringBuilder sb = new StringBuilder();
        for (String l : lines) {
            int e = l.length();
            while (e > 0 && Character.isWhitespace(l.charAt(e - 1))) e--;
            sb.append(l, 0, e).append('\n');
        }
        String r = sb.toString();
        int e = r.length();
        while (e > 0 && r.charAt(e - 1) == '\n') e--;
        return r.substring(0, e);
    }

    static byte[] readAll(File f) throws IOException {
        if (!f.exists()) return new byte[0];
        InputStream in = new FileInputStream(f);
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int k;
        while ((k = in.read(buf)) > 0) bo.write(buf, 0, k);
        in.close();
        return bo.toByteArray();
    }

    static String b64(String s) {
        return Base64.getEncoder().encodeToString(s.getBytes(StandardCharsets.UTF_8));
    }
}

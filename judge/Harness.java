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
 *        java judge/Harness.java cli P01               (judges problems/P01-.../Main.java)
 *        java judge/Harness.java cli P01 MyMain.java   (judges another file)
 *        java judge/Harness.java build                 (regenerates tests/*.out and data/*.js)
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
            LOG = args.length > 5 && args[5].equals("log");
            web(args[1], args[2], Integer.parseInt(args[3]), Long.parseLong(args[4]));
        } else if (args.length >= 2 && args[0].equals("cli")) {
            boolean ref = args.length > 2 && args[2].equals("--solution");
            int code = cli(args[1], ref ? null : (args.length > 2 ? args[2] : null), ref);
            System.exit(code);
        } else if (args.length >= 1 && args[0].equals("build")) {
            System.exit(build(args.length > 1 && args[1].equals("--verify")));
        } else {
            REAL_OUT.println("Usage:");
            REAL_OUT.println("  java judge/Harness.java cli P01                 judge problems/P01-*/Main.java");
            REAL_OUT.println("  java judge/Harness.java cli P01 path/Main.java  judge another file");
            REAL_OUT.println("  java judge/Harness.java cli P01 --solution      judge the reference solution");
            REAL_OUT.println("  java judge/Harness.java build [--verify]        regenerate expected outputs + website data");
        }
    }

    // ------------------------------------------------------------------ web mode
    /**
     * srcPrefix is a flat prefix in CheerpJ's read-only /str/ mount, e.g. "/str/r123.":
     * the page stores the code as r123.Main.java and the inputs as r123.0.in, r123.1.in, ...
     * The source is copied into the writable workDir first, because javac needs a real Main.java.
     */
    static void web(String srcPrefix, String workDir, int n, long timeout) throws Exception {
        File work = new File(workDir);
        File src = new File(work, "src");
        File classes = new File(work, "classes");
        src.mkdirs();
        classes.mkdirs();
        File main = new File(src, "Main.java");
        OutputStream os = new FileOutputStream(main);
        os.write(readPath(srcPrefix + "Main.java"));
        os.close();
        StringBuilder rep = new StringBuilder();
        log("source copied (" + main.length() + " bytes), compiling");
        String compileMsg = compile(main, classes);
        log(compileMsg == null ? "compiled OK" : "compile error");
        if (compileMsg != null) {
            rep.append("COMPILE ERROR ").append(b64(compileMsg)).append('\n');
        } else {
            rep.append("COMPILE OK -\n");
            for (int i = 0; i < n; i++) {
                byte[] in = readPath(srcPrefix + i + ".in");
                log("case " + i + " start");
                Result r = runOnce(classes, in, timeout);
                log("case " + i + " " + r.status + " in " + r.millis + " ms");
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

    static boolean LOG = false;
    static void log(String m) { if (LOG) { REAL_ERR.println("[judge] " + m); REAL_ERR.flush(); } }

    static byte[] readPath(String path) throws IOException {
        InputStream in;
        try { in = new FileInputStream(path); } catch (FileNotFoundException e) { return new byte[0]; }
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int k;
        while ((k = in.read(buf)) > 0) bo.write(buf, 0, k);
        in.close();
        return bo.toByteArray();
    }

    // ------------------------------------------------------------------ cli mode
    static File problemDir(File root, String id) {
        File[] dirs = new File(root, "problems").listFiles();
        if (dirs != null) for (File d : dirs)
            if (d.getName().equalsIgnoreCase(id) || d.getName().toUpperCase().startsWith(id.toUpperCase() + "-")) return d;
        return null;
    }

    static int cli(String id, String mainPath, boolean reference) throws Exception {
        File root = findRoot();
        File pd = problemDir(root, id);
        if (pd == null) { REAL_OUT.println("No problem " + id + " under " + new File(root, "problems")); return 2; }
        File testsDir = new File(pd, "tests");
        File src = mainPath != null ? new File(mainPath) : reference ? new File(pd, "solution/Main.java") : new File(pd, "Main.java");
        if (!src.exists()) { REAL_OUT.println("Can't find " + src); return 2; }

        File classes = new File(System.getProperty("java.io.tmpdir"), "javaarena-" + System.nanoTime());
        classes.mkdirs();
        REAL_OUT.println("Judging " + src + " on " + pd.getName());
        String[] cmd = null;                       // non-Java solutions run as a separate process
        String name = src.getName().toLowerCase();
        if (name.endsWith(".cpp") || name.endsWith(".cc")) {
            File bin = new File(classes, "a.out");
            String err = runProcess(new String[]{"g++", "-O2", "-std=c++17", "-o", bin.getPath(), src.getPath()}, new byte[0], 60000).err;
            if (!bin.exists()) { REAL_OUT.println("\u001B[33mCompile Error\u001B[0m\n" + err); return 1; }
            cmd = new String[]{bin.getPath()};
        } else if (name.endsWith(".py")) {
            cmd = new String[]{pythonCommand(), src.getPath()};
        } else {
            String msg = compile(src, classes);
            if (msg != null) { REAL_OUT.println("\u001B[33mCompile Error\u001B[0m\n" + msg); return 1; }
        }
        Map<String, String> fm = new HashMap<String, String>();
        frontMatter(text(new File(pd, "README.md")), fm);
        long limit = fm.containsKey("limit") ? Long.parseLong(fm.get("limit")) : 2000;

        int count = 0; while (new File(testsDir, (count + 1) + ".in").exists()) count++;
        int passed = 0; long worst = 0;
        for (int i = 1; i <= count; i++) {
            byte[] in = readAll(new File(testsDir, i + ".in"));
            String expected = new String(readAll(new File(testsDir, i + ".out")), StandardCharsets.UTF_8);
            Result r = cmd != null ? runProcess(cmd, in, limit * 3) : runOnce(classes, in, Math.max(5000, limit * 3));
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
        REAL_OUT.println("\u001B[32mAccepted\u001B[0m  " + passed + "/" + count + " tests passed, slowest " + worst + " ms"
                + (worst > limit ? "  (over the " + limit + " ms target: try a faster approach)" : ""));
        return 0;
    }

    // ------------------------------------------------------------------ build mode
    /** Runs every reference solution, writes tests/N.out and data/problems.js + data/lessons.js. */
    static int build(boolean verify) throws Exception {
        File root = findRoot();
        File[] dirs = new File(root, "problems").listFiles();
        Arrays.sort(dirs);
        StringBuilder js = new StringBuilder("// Generated by: java judge/Harness.java build. Do not edit by hand.\nwindow.PROBLEMS = [\n");
        int failures = 0, n = 0;
        for (File pd : dirs) {
            if (!pd.isDirectory()) continue;
            Map<String, String> fm = new LinkedHashMap<String, String>();
            String body = frontMatter(text(new File(pd, "README.md")), fm);
            body = body.replaceFirst("^#[^\n]*\n", "").trim();
            String statement = body, hints = "", editorial = "";
            int h = body.indexOf("\n## Hints"), e = body.indexOf("\n## Editorial");
            if (e >= 0) { editorial = body.substring(body.indexOf('\n', e + 1) + 1).trim(); body = body.substring(0, e); }
            if (h >= 0) { hints = body.substring(body.indexOf('\n', h + 1) + 1).trim(); body = body.substring(0, h); }
            statement = body.trim();

            File classes = new File(System.getProperty("java.io.tmpdir"), "javaarena-build-" + pd.getName() + System.nanoTime());
            classes.mkdirs();
            String msg = compile(new File(pd, "solution/Main.java"), classes);
            if (msg != null) { REAL_OUT.println("COMPILE ERROR in " + pd.getName() + "\n" + msg); failures++; continue; }
            List<String[]> tests = new ArrayList<String[]>();
            int samples = Integer.parseInt(fm.get("samples").trim());
            String[][] others = {{"solution/main.cpp", "cpp"}, {"solution/main.py", "py"}};
            String[][] otherCmd = new String[2][];
            if (verify) {
                File cpp = new File(pd, "solution/main.cpp"), py = new File(pd, "solution/main.py");
                if (cpp.exists()) {
                    File bin = new File(classes, "sol.bin");
                    runProcess(new String[]{"g++", "-O2", "-std=c++17", "-o", bin.getPath(), cpp.getPath()}, new byte[0], 120000);
                    if (bin.exists()) otherCmd[0] = new String[]{bin.getPath()};
                    else { REAL_OUT.println(pd.getName() + ": C++ solution failed to compile"); failures++; }
                }
                if (py.exists()) otherCmd[1] = new String[]{pythonCommand(), py.getPath()};
            }
            long slowest = 0;
            for (int i = 1; new File(pd, "tests/" + i + ".in").exists(); i++) {
                byte[] in = readAll(new File(pd, "tests/" + i + ".in"));
                Result r = runOnce(classes, in, 20000);
                slowest = Math.max(slowest, r.millis);
                if (!r.status.equals("OK")) { REAL_OUT.println(pd.getName() + " test " + i + ": " + r.status + "\n" + r.err); failures++; }
                Writer w = new OutputStreamWriter(new FileOutputStream(new File(pd, "tests/" + i + ".out")), StandardCharsets.UTF_8);
                w.write(r.out); w.close();
                for (int k = 0; k < 2; k++) {
                    if (otherCmd[k] == null) continue;
                    Result o = runProcess(otherCmd[k], in, 120000);
                    if (!o.status.equals("OK") || !same(o.out, r.out)) {
                        REAL_OUT.println("MISMATCH " + pd.getName() + " test " + i + " " + others[k][1] + ": " + o.status + " " + o.err.trim());
                        failures++;
                    }
                }
                if (i <= samples) tests.add(new String[]{new String(in, StandardCharsets.UTF_8), r.out});
            }
            int testCount = 0; while (new File(pd, "tests/" + (testCount + 1) + ".in").exists()) testCount++;
            js.append("{");
            js.append("id:").append(q(fm.get("id"))).append(",dir:").append(q(pd.getName()));
            for (String k : new String[]{"title", "difficulty", "module", "book"}) js.append(',').append(k).append(':').append(q(fm.get(k)));
            js.append(",co:").append(Integer.parseInt(fm.get("co").trim()));
            js.append(",samples:").append(samples).append(",testCount:").append(testCount);
            for (String k : new String[]{"tier", "rating", "limit"}) if (fm.containsKey(k)) js.append(',').append(k).append(':').append(Long.parseLong(fm.get(k).trim()));
            js.append(",tags:[");
            String[] tags = fm.get("tags").split(",");
            for (int i = 0; i < tags.length; i++) js.append(i > 0 ? "," : "").append(q(tags[i].trim()));
            js.append("],statement:").append(q(statement));
            js.append(",hints:[");
            int hi = 0;
            for (String line : hints.split("\n")) if (line.startsWith("- ")) js.append(hi++ > 0 ? "," : "").append(q(line.substring(2).trim()));
            js.append("],editorial:").append(q(editorial));
            js.append(",starter:").append(q(text(new File(pd, "Main.java"))));
            js.append(",solution:").append(q(text(new File(pd, "solution/Main.java"))));
            if (new File(pd, "solution/main.cpp").exists()) js.append(",solutionCpp:").append(q(text(new File(pd, "solution/main.cpp"))));
            if (new File(pd, "solution/main.py").exists()) js.append(",solutionPy:").append(q(text(new File(pd, "solution/main.py"))));
            js.append(",tests:[");
            for (int i = 0; i < tests.size(); i++) js.append(i > 0 ? "," : "").append("[").append(q(tests.get(i)[0])).append(",").append(q(tests.get(i)[1])).append("]");
            js.append("]},\n");
            n++;
            REAL_OUT.println("ok  " + pd.getName() + "  (" + testCount + " tests, slowest " + slowest + " ms)");
        }
        js.append("];\n");
        File data = new File(root, "data");
        data.mkdirs();
        writeText(new File(data, "problems.js"), js.toString());

        // lessons
        File[] lessons = new File(root, "learn").listFiles();
        StringBuilder lj = new StringBuilder("// Generated by: java judge/Harness.java build. Do not edit by hand.\nwindow.LESSONS = [\n");
        if (lessons != null) {
            Arrays.sort(lessons);
            for (File f : lessons) {
                if (!f.getName().endsWith(".md")) continue;
                Map<String, String> fm = new LinkedHashMap<String, String>();
                String body = frontMatter(text(f), fm);
                lj.append("{slug:").append(q(f.getName().replace(".md", "")));
                for (Map.Entry<String, String> en : fm.entrySet()) lj.append(',').append(en.getKey()).append(':').append(q(en.getValue()));
                lj.append(",body:").append(q(body.trim())).append("},\n");
            }
        }
        lj.append("];\n");
        writeText(new File(data, "lessons.js"), lj.toString());
        REAL_OUT.println(n + " problems built, " + failures + " failures");
        return failures == 0 ? 0 : 1;
    }

    static String frontMatter(String s, Map<String, String> out) {
        s = s.replace("\r\n", "\n");
        if (!s.startsWith("---\n")) return s;
        int end = s.indexOf("\n---\n", 4);
        for (String line : s.substring(4, end).split("\n")) {
            int c = line.indexOf(':');
            if (c > 0) out.put(line.substring(0, c).trim(), line.substring(c + 1).trim());
        }
        return s.substring(end + 5);
    }

    static String text(File f) throws IOException { return new String(readAll(f), StandardCharsets.UTF_8); }

    static void writeText(File f, String s) throws IOException {
        Writer w = new OutputStreamWriter(new FileOutputStream(f), StandardCharsets.UTF_8);
        w.write(s); w.close();
    }

    /** JSON string literal (also valid JavaScript). */
    static String q(String s) {
        if (s == null) return "null";
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': break;
                case '\t': sb.append("\\t"); break;
                case '<': sb.append("\\u003c"); break;
                default:
                    if (c < 0x20 || c == 0x2028 || c == 0x2029) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        return sb.append('"').toString();
    }

    static File findRoot() {
        File f; try { f = new File(".").getCanonicalFile(); } catch (IOException e) { f = new File(".").getAbsoluteFile(); }
        while (f != null) { if (new File(f, "problems").isDirectory()) return f; f = f.getParentFile(); }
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
        if (sw.toString().contains("file not found"))
            sw.write("\n[judge debug] path=" + src.getPath() + " exists=" + src.exists() + " length=" + src.length()
                    + " user.dir=" + System.getProperty("user.dir"));
        String s = sw.toString().replace(src.getPath(), "Main.java").replace(src.getAbsolutePath(), "Main.java");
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
                        log("loading Main");
                        Class<?> c = loader.loadClass("Main");
                        log("invoking main");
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
            log("main thread joined, alive=" + t.isAlive() + " group=" + group.activeCount());
            // also wait for threads the program started itself (producer/consumer etc.)
            while (group.activeCount() > 0 && System.currentTimeMillis() - start < timeout) Thread.sleep(2);
            r.millis = System.currentTimeMillis() - start;
            if (group.activeCount() > 0) {
                r.status = "TLE";
                Thread[] ts = new Thread[group.activeCount() + 8];
                int k = group.enumerate(ts);
                for (int i = 0; i < k; i++) {
                    ts[i].interrupt();
                    try { Thread.class.getMethod("stop").invoke(ts[i]); } catch (Throwable ignore) { } // gone in newer JDKs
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

    static String pythonCommand() {
        String os = System.getProperty("os.name", "").toLowerCase();
        return os.contains("win") ? "python" : "python3";
    }

    /** Runs an external program (C++ binary, Python) with the given stdin. */
    static Result runProcess(String[] cmd, byte[] input, long timeout) {
        Result r = new Result();
        long start = System.currentTimeMillis();
        try {
            File inFile = File.createTempFile("ja-in", ".txt"), outFile = File.createTempFile("ja-out", ".txt"), errFile = File.createTempFile("ja-err", ".txt");
            OutputStream os = new FileOutputStream(inFile); os.write(input); os.close();
            ProcessBuilder pb = new ProcessBuilder(cmd);
            pb.redirectInput(inFile); pb.redirectOutput(outFile); pb.redirectError(errFile);
            Process p = pb.start();
            boolean done = p.waitFor(timeout, java.util.concurrent.TimeUnit.MILLISECONDS);
            r.millis = System.currentTimeMillis() - start;
            if (!done) { p.destroyForcibly(); r.status = "TLE"; }
            else r.status = p.exitValue() == 0 ? "OK" : "RE";
            r.out = new String(readAll(outFile), StandardCharsets.UTF_8);
            r.err = new String(readAll(errFile), StandardCharsets.UTF_8);
            inFile.delete(); outFile.delete(); errFile.delete();
        } catch (Exception e) {
            r.status = "RE";
            r.err = "Could not run " + cmd[0] + ": " + e.getMessage();
        }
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

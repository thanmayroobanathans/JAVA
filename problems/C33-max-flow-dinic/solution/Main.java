import java.io.*;
import java.util.*;

public class Main {
    static FastReader in;
    static PrintWriter out;

    public static void main(String[] args) throws IOException {
        in = new FastReader(System.in);
        out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        solve();
        out.flush();
    }

    static void solve() throws IOException {
        int n = in.nextInt(), m = in.nextInt();
        N = n;
        head = new int[n + 1];
        Arrays.fill(head, -1);
        to = new int[2 * m]; nxt = new int[2 * m]; cap = new long[2 * m];
        for (int i = 0; i < m; i++) {
            int a = in.nextInt(), b = in.nextInt();
            long c = in.nextInt();
            addEdge(a, b, c);
        }
        long flow = 0;
        level = new int[n + 1];
        it = new int[n + 1];
        while (bfs(1, n)) {
            System.arraycopy(head, 0, it, 0, n + 1);
            long f;
            while ((f = dfs(1, n, Long.MAX_VALUE)) > 0) flow += f;
        }
        out.println(flow);
    }

    static int N, edges = 0;
    static int[] head, to, nxt, level, it;
    static long[] cap;

    static void addEdge(int a, int b, long c) {
        to[edges] = b; cap[edges] = c; nxt[edges] = head[a]; head[a] = edges++;
        to[edges] = a; cap[edges] = 0; nxt[edges] = head[b]; head[b] = edges++;
    }

    static boolean bfs(int s, int t) {
        Arrays.fill(level, -1);
        int[] q = new int[N + 1];
        int qh = 0, qt = 0;
        q[qt++] = s; level[s] = 0;
        while (qh < qt) {
            int u = q[qh++];
            for (int e = head[u]; e != -1; e = nxt[e])
                if (cap[e] > 0 && level[to[e]] == -1) { level[to[e]] = level[u] + 1; q[qt++] = to[e]; }
        }
        return level[t] != -1;
    }

    static long dfs(int u, int t, long f) {
        if (u == t) return f;
        for (; it[u] != -1; it[u] = nxt[it[u]]) {
            int e = it[u], v = to[e];
            if (cap[e] > 0 && level[v] == level[u] + 1) {
                long d = dfs(v, t, Math.min(f, cap[e]));
                if (d > 0) { cap[e] -= d; cap[e ^ 1] += d; return d; }
            }
        }
        return 0;
    }

    /** Fast input: reads bytes in 64 KB chunks. Much faster than Scanner. */
    static class FastReader {
        private final InputStream stream;
        private final byte[] buf = new byte[1 << 16];
        private int len = 0, ptr = 0;

        FastReader(InputStream stream) { this.stream = stream; }

        private int read() throws IOException {
            if (ptr == len) {
                len = stream.read(buf, 0, buf.length);
                ptr = 0;
                if (len <= 0) { len = 0; return -1; }
            }
            return buf[ptr++];
        }

        int nextInt() throws IOException { return (int) nextLong(); }

        long nextLong() throws IOException {
            int c = read();
            while (c != '-' && (c < '0' || c > '9')) {
                if (c == -1) throw new IOException("Unexpected end of input");
                c = read();
            }
            boolean neg = c == '-';
            if (neg) c = read();
            long r = 0;
            while (c >= '0' && c <= '9') { r = r * 10 + (c - '0'); c = read(); }
            return neg ? -r : r;
        }

        String next() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') c = read();
            StringBuilder sb = new StringBuilder();
            while (c != -1 && c > ' ') { sb.append((char) c); c = read(); }
            return sb.toString();
        }
    }
}

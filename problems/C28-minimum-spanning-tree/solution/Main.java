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
        int[] ea = new int[m], eb = new int[m];
        long[] key = new long[m];
        for (int i = 0; i < m; i++) {
            ea[i] = in.nextInt(); eb[i] = in.nextInt();
            key[i] = (long) in.nextInt() << 20 | i;     // weight in high bits, index in low bits
        }
        Arrays.sort(key);
        parent = new int[n + 1];
        for (int i = 1; i <= n; i++) parent[i] = i;
        long cost = 0;
        int used = 0;
        for (long k : key) {
            int i = (int) (k & ((1 << 20) - 1));
            int a = find(ea[i]), b = find(eb[i]);
            if (a == b) continue;
            parent[a] = b;
            cost += k >> 20;
            used++;
        }
        out.println(used == n - 1 ? String.valueOf(cost) : "IMPOSSIBLE");
    }

    static int[] parent;

    static int find(int x) {
        while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; }
        return x;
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

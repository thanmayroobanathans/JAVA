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
        int n = in.nextInt(), q = in.nextInt();
        int size = 1;
        while (size < n) size <<= 1;
        long[] t = new long[2 * size];
        Arrays.fill(t, Long.MAX_VALUE);
        for (int i = 0; i < n; i++) t[size + i] = in.nextInt();
        for (int p = size - 1; p >= 1; p--) t[p] = Math.min(t[2 * p], t[2 * p + 1]);
        while (q-- > 0) {
            int type = in.nextInt();
            if (type == 1) {
                int p = size + in.nextInt() - 1;
                t[p] = in.nextInt();
                for (p >>= 1; p >= 1; p >>= 1) t[p] = Math.min(t[2 * p], t[2 * p + 1]);
            } else {
                int l = size + in.nextInt() - 1, r = size + in.nextInt();   // [l, r)
                long res = Long.MAX_VALUE;
                while (l < r) {
                    if ((l & 1) == 1) res = Math.min(res, t[l++]);
                    if ((r & 1) == 1) res = Math.min(res, t[--r]);
                    l >>= 1; r >>= 1;
                }
                out.println(res);
            }
        }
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

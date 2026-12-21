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
        long[] bit = new long[n + 1], a = new long[n + 1];
        for (int i = 1; i <= n; i++) { a[i] = in.nextInt(); add(bit, i, a[i]); }
        while (q-- > 0) {
            int t = in.nextInt();
            if (t == 1) {
                int i = in.nextInt(); long x = in.nextInt();
                add(bit, i, x - a[i]); a[i] = x;
            } else {
                int l = in.nextInt(), r = in.nextInt();
                out.println(sum(bit, r) - sum(bit, l - 1));
            }
        }
    }

    static void add(long[] bit, int i, long delta) {
        for (; i < bit.length; i += i & -i) bit[i] += delta;
    }

    static long sum(long[] bit, int i) {
        long s = 0;
        for (; i > 0; i -= i & -i) s += bit[i];
        return s;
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

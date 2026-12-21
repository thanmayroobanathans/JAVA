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
        int t = in.nextInt();
        while (t-- > 0) {
            long n = in.nextLong();
            long[][] r = {{1, 0}, {0, 1}}, b = {{1, 1}, {1, 0}};
            while (n > 0) {
                if ((n & 1) == 1) r = mul(r, b);
                b = mul(b, b);
                n >>= 1;
            }
            out.println(r[0][1]);
        }
    }

    static final long MOD = 1_000_000_007L;

    static long[][] mul(long[][] x, long[][] y) {
        long[][] z = new long[2][2];
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                z[i][j] = (x[i][0] * y[0][j] + x[i][1] * y[1][j]) % MOD;
        return z;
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

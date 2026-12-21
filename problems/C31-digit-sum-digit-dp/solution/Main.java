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
        free = new long[20][200];
        free[0][0] = 1;
        for (int p = 1; p < 20; p++)
            for (int s = 0; s < 200; s++)
                for (int d = 0; d <= 9 && d <= s; d++) free[p][s] += free[p - 1][s - d];
        int t = in.nextInt();
        while (t-- > 0) {
            long l = in.nextLong(), r = in.nextLong();
            int s = in.nextInt();
            out.println(count(r, s) - (l == 0 ? 0 : count(l - 1, s)));
        }
    }

    static long[][] free;

    /** How many x in [0, X] have digit sum s. */
    static long count(long x, int s) {
        char[] dg = Long.toString(x).toCharArray();
        long res = 0;
        int rem = s;
        for (int i = 0; i < dg.length; i++) {
            int left = dg.length - 1 - i, cur = dg[i] - '0';
            for (int d = 0; d < cur && d <= rem; d++) res += free[left][rem - d];
            rem -= cur;
            if (rem < 0) return res;
        }
        return rem == 0 ? res + 1 : res;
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

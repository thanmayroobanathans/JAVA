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
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        int[] ql = new int[q], qr = new int[q];
        Integer[] idx = new Integer[q];
        for (int i = 0; i < q; i++) { ql[i] = in.nextInt() - 1; qr[i] = in.nextInt() - 1; idx[i] = i; }
        final int B = Math.max(1, (int) (n / Math.sqrt(q)));
        Arrays.sort(idx, (x, y) -> {
            int bx = ql[x] / B, by = ql[y] / B;
            if (bx != by) return bx - by;
            return (bx & 1) == 0 ? qr[x] - qr[y] : qr[y] - qr[x];
        });
        int[] cnt = new int[1_000_001];
        int[] ans = new int[q];
        int L = 0, R = -1, distinct = 0;
        for (int k : idx) {
            while (R < qr[k]) if (cnt[a[++R]]++ == 0) distinct++;
            while (L > ql[k]) if (cnt[a[--L]]++ == 0) distinct++;
            while (R > qr[k]) if (--cnt[a[R--]] == 0) distinct--;
            while (L < ql[k]) if (--cnt[a[L++]] == 0) distinct--;
            ans[k] = distinct;
        }
        for (int x : ans) out.println(x);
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

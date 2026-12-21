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
        N = n;
        sum = new long[4 * n];
        lazy = new long[4 * n];
        long[] a = new long[n];
        for (int i = 0; i < n; i++) a[i] = in.nextInt();
        build(1, 0, n - 1, a);
        while (q-- > 0) {
            int t = in.nextInt(), l = in.nextInt() - 1, r = in.nextInt() - 1;
            if (t == 1) update(1, 0, n - 1, l, r, in.nextInt());
            else out.println(query(1, 0, n - 1, l, r));
        }
    }

    static int N;
    static long[] sum, lazy;

    static void build(int node, int lo, int hi, long[] a) {
        if (lo == hi) { sum[node] = a[lo]; return; }
        int mid = (lo + hi) / 2;
        build(2 * node, lo, mid, a);
        build(2 * node + 1, mid + 1, hi, a);
        sum[node] = sum[2 * node] + sum[2 * node + 1];
    }

    static void apply(int node, int lo, int hi, long x) {
        sum[node] += x * (hi - lo + 1);
        lazy[node] += x;
    }

    static void push(int node, int lo, int hi) {
        if (lazy[node] == 0) return;
        int mid = (lo + hi) / 2;
        apply(2 * node, lo, mid, lazy[node]);
        apply(2 * node + 1, mid + 1, hi, lazy[node]);
        lazy[node] = 0;
    }

    static void update(int node, int lo, int hi, int l, int r, long x) {
        if (r < lo || hi < l) return;
        if (l <= lo && hi <= r) { apply(node, lo, hi, x); return; }
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        update(2 * node, lo, mid, l, r, x);
        update(2 * node + 1, mid + 1, hi, l, r, x);
        sum[node] = sum[2 * node] + sum[2 * node + 1];
    }

    static long query(int node, int lo, int hi, int l, int r) {
        if (r < lo || hi < l) return 0;
        if (l <= lo && hi <= r) return sum[node];
        push(node, lo, hi);
        int mid = (lo + hi) / 2;
        return query(2 * node, lo, mid, l, r) + query(2 * node + 1, mid + 1, hi, l, r);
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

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
        int[] ha = new int[n + 1], hb = new int[n + 1], na = new int[m], nb = new int[m], ta = new int[m], tb = new int[m];
        Arrays.fill(ha, -1); Arrays.fill(hb, -1);
        for (int i = 0; i < m; i++) {
            int a = in.nextInt(), b = in.nextInt();
            ta[i] = b; na[i] = ha[a]; ha[a] = i;   // forward
            tb[i] = a; nb[i] = hb[b]; hb[b] = i;   // reversed
        }
        int[] order = new int[n], it = new int[n + 1], stack = new int[n];
        boolean[] seen = new boolean[n + 1];
        int cnt = 0;
        for (int s = 1; s <= n; s++) {
            if (seen[s]) continue;
            int top = 0;
            stack[top++] = s; seen[s] = true; it[s] = ha[s];
            while (top > 0) {
                int u = stack[top - 1];
                if (it[u] != -1) {
                    int v = ta[it[u]]; it[u] = na[it[u]];
                    if (!seen[v]) { seen[v] = true; it[v] = ha[v]; stack[top++] = v; }
                } else { order[cnt++] = u; top--; }
            }
        }
        int[] comp = new int[n + 1];
        Arrays.fill(comp, -1);
        int comps = 0, largest = 0;
        for (int i = n - 1; i >= 0; i--) {
            int s = order[i];
            if (comp[s] != -1) continue;
            int top = 0, size = 0;
            stack[top++] = s; comp[s] = comps;
            while (top > 0) {
                int u = stack[--top]; size++;
                for (int e = hb[u]; e != -1; e = nb[e]) if (comp[tb[e]] == -1) { comp[tb[e]] = comps; stack[top++] = tb[e]; }
            }
            comps++;
            largest = Math.max(largest, size);
        }
        out.println(comps + " " + largest);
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

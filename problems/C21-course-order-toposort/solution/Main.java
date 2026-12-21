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
        int[] head = new int[n + 1], nxt = new int[m], to = new int[m], indeg = new int[n + 1];
        Arrays.fill(head, -1);
        for (int i = 0; i < m; i++) {
            int a = in.nextInt(), b = in.nextInt();
            to[i] = b; nxt[i] = head[a]; head[a] = i; indeg[b]++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
        for (int i = 1; i <= n; i++) if (indeg[i] == 0) pq.add(i);
        StringBuilder sb = new StringBuilder();
        int taken = 0;
        while (!pq.isEmpty()) {
            int u = pq.poll();
            if (taken++ > 0) sb.append(' ');
            sb.append(u);
            for (int e = head[u]; e != -1; e = nxt[e]) if (--indeg[to[e]] == 0) pq.add(to[e]);
        }
        out.println(taken == n ? sb.toString() : "IMPOSSIBLE");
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

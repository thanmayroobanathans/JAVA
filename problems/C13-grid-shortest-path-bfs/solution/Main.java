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
        int h = in.nextInt(), w = in.nextInt();
        char[][] g = new char[h][];
        int start = -1, end = -1;
        for (int r = 0; r < h; r++) {
            g[r] = in.next().toCharArray();
            for (int c = 0; c < w; c++) {
                if (g[r][c] == 'S') start = r * w + c;
                if (g[r][c] == 'E') end = r * w + c;
            }
        }
        int[] dist = new int[h * w];
        Arrays.fill(dist, -1);
        int[] queue = new int[h * w];
        int head = 0, tail = 0;
        queue[tail++] = start;
        dist[start] = 0;
        int[] dr = {-1, 1, 0, 0}, dc = {0, 0, -1, 1};
        while (head < tail) {
            int cur = queue[head++], r = cur / w, c = cur % w;
            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d], nc = c + dc[d];
                if (nr < 0 || nc < 0 || nr >= h || nc >= w || g[nr][nc] == '#') continue;
                int id = nr * w + nc;
                if (dist[id] != -1) continue;
                dist[id] = dist[cur] + 1;
                queue[tail++] = id;
            }
        }
        out.println(dist[end]);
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

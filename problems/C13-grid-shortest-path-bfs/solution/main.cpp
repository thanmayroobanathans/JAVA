#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int h, w; cin >> h >> w; vector<string> g(h); int s = -1, e = -1;
    for (int r = 0; r < h; r++) { cin >> g[r]; for (int c = 0; c < w; c++) { if (g[r][c] == 'S') s = r * w + c; if (g[r][c] == 'E') e = r * w + c; } }
    vector<int> dist(h * w, -1), q(h * w); int hd = 0, tl = 0; q[tl++] = s; dist[s] = 0;
    int dr[] = {-1, 1, 0, 0}, dc[] = {0, 0, -1, 1};
    while (hd < tl) { int cur = q[hd++], r = cur / w, c = cur % w;
        for (int d = 0; d < 4; d++) { int nr = r + dr[d], nc = c + dc[d];
            if (nr < 0 || nc < 0 || nr >= h || nc >= w || g[nr][nc] == '#') continue; int id = nr * w + nc;
            if (dist[id] != -1) continue; dist[id] = dist[cur] + 1; q[tl++] = id; } }
    cout << dist[e] << "\n";
}

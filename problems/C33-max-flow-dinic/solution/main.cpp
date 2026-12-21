#include <bits/stdc++.h>
using namespace std;
struct E { int to; long long cap; };
vector<E> es; vector<vector<int>> g; vector<int> lvl, itr; int n;
void addE(int a, int b, long long c) { g[a].push_back(es.size()); es.push_back({b, c}); g[b].push_back(es.size()); es.push_back({a, 0}); }
bool bfs(int s, int t) { lvl.assign(n + 1, -1); queue<int> q; q.push(s); lvl[s] = 0;
    while (!q.empty()) { int u = q.front(); q.pop(); for (int id : g[u]) if (es[id].cap > 0 && lvl[es[id].to] < 0) { lvl[es[id].to] = lvl[u] + 1; q.push(es[id].to); } }
    return lvl[t] >= 0; }
long long dfs(int u, int t, long long f) { if (u == t) return f;
    for (int &i = itr[u]; i < (int)g[u].size(); i++) { int id = g[u][i]; int v = es[id].to;
        if (es[id].cap > 0 && lvl[v] == lvl[u] + 1) { long long d = dfs(v, t, min(f, es[id].cap)); if (d > 0) { es[id].cap -= d; es[id ^ 1].cap += d; return d; } } }
    return 0; }
int main() {
    int m; cin >> n >> m; g.assign(n + 1, {});
    for (int i = 0; i < m; i++) { int a, b; long long c; cin >> a >> b >> c; addE(a, b, c); }
    long long flow = 0; while (bfs(1, n)) { itr.assign(n + 1, 0); long long f; while ((f = dfs(1, n, LLONG_MAX)) > 0) flow += f; }
    cout << flow << "\n";
}

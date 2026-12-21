#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, q; cin >> n >> q; vector<vector<int>> adj(n + 1);
    for (int i = 0; i < n - 1; i++) { int a, b; cin >> a >> b; adj[a].push_back(b); adj[b].push_back(a); }
    int LOG = 1; while ((1 << LOG) < n) LOG++;
    vector<vector<int>> up(LOG + 1, vector<int>(n + 1, 1)); vector<int> depth(n + 1, 0), order; order.reserve(n); vector<char> seen(n + 1, 0);
    order.push_back(1); seen[1] = 1;
    for (int i = 0; i < (int)order.size(); i++) { int u = order[i]; for (int v : adj[u]) if (!seen[v]) { seen[v] = 1; depth[v] = depth[u] + 1; up[0][v] = u; order.push_back(v); } }
    for (int k = 1; k <= LOG; k++) for (int v = 1; v <= n; v++) up[k][v] = up[k-1][up[k-1][v]];
    while (q--) { int u, v; cin >> u >> v; int a = u, b = v; if (depth[a] < depth[b]) swap(a, b);
        int diff = depth[a] - depth[b]; for (int k = 0; diff; k++, diff >>= 1) if (diff & 1) a = up[k][a];
        if (a != b) { for (int k = LOG; k >= 0; k--) if (up[k][a] != up[k][b]) { a = up[k][a]; b = up[k][b]; } a = up[0][a]; }
        cout << depth[u] + depth[v] - 2 * depth[a] << "\n"; }
}

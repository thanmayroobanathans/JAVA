#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, m; cin >> n >> m; vector<vector<pair<int,long long>>> adj(n + 1);
    for (int i = 0; i < m; i++) { int a, b; long long w; cin >> a >> b >> w; adj[a].push_back({b, w}); }
    const long long INF = LLONG_MAX; vector<long long> d(n + 1, INF); d[1] = 0;
    priority_queue<pair<long long,int>, vector<pair<long long,int>>, greater<>> pq; pq.push({0, 1});
    while (!pq.empty()) { auto [du, u] = pq.top(); pq.pop(); if (du != d[u]) continue;
        for (auto [v, w] : adj[u]) if (du + w < d[v]) { d[v] = du + w; pq.push({d[v], v}); } }
    for (int i = 1; i <= n; i++) cout << (d[i] == INF ? -1 : d[i]) << (i == n ? "\n" : " ");
}

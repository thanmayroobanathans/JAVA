#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, m; cin >> n >> m; vector<vector<int>> g(n + 1), rg(n + 1);
    for (int i = 0; i < m; i++) { int a, b; cin >> a >> b; g[a].push_back(b); rg[b].push_back(a); }
    vector<int> order, it(n + 1, 0); vector<char> seen(n + 1, 0);
    for (int s = 1; s <= n; s++) { if (seen[s]) continue; vector<int> st = {s}; seen[s] = 1;
        while (!st.empty()) { int u = st.back(); if (it[u] < (int)g[u].size()) { int v = g[u][it[u]++]; if (!seen[v]) { seen[v] = 1; st.push_back(v); } } else { order.push_back(u); st.pop_back(); } } }
    vector<int> comp(n + 1, -1); int comps = 0, largest = 0;
    for (int i = n - 1; i >= 0; i--) { int s = order[i]; if (comp[s] != -1) continue; vector<int> st = {s}; comp[s] = comps; int size = 0;
        while (!st.empty()) { int u = st.back(); st.pop_back(); size++; for (int v : rg[u]) if (comp[v] == -1) { comp[v] = comps; st.push_back(v); } }
        comps++; largest = max(largest, size); }
    cout << comps << " " << largest << "\n";
}

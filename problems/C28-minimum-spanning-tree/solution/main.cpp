#include <bits/stdc++.h>
using namespace std;
vector<int> p; int find(int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, m; cin >> n >> m; vector<array<int,3>> e(m); for (auto &x : e) cin >> x[1] >> x[2] >> x[0];
    sort(e.begin(), e.end()); p.resize(n + 1); iota(p.begin(), p.end(), 0); long long cost = 0; int used = 0;
    for (auto &x : e) { int a = find(x[1]), b = find(x[2]); if (a == b) continue; p[a] = b; cost += x[0]; used++; }
    if (used == n - 1) cout << cost << "\n"; else cout << "IMPOSSIBLE\n";
}

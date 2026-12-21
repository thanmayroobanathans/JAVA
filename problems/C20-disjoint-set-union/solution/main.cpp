#include <bits/stdc++.h>
using namespace std;
vector<int> p, sz;
int find(int x) { while (p[x] != x) { p[x] = p[p[x]]; x = p[x]; } return x; }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, q; cin >> n >> q; p.resize(n + 1); sz.assign(n + 1, 1); iota(p.begin(), p.end(), 0); int groups = n;
    while (q--) { char op; int a, b; cin >> op >> a >> b; a = find(a); b = find(b);
        if (op == '?') cout << (a == b ? "YES" : "NO") << "\n";
        else if (a != b) { if (sz[a] < sz[b]) swap(a, b); p[b] = a; sz[a] += sz[b]; groups--; } }
    cout << groups << "\n";
}

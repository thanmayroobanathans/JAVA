#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, q; cin >> n >> q; int sz = 1; while (sz < n) sz <<= 1; vector<long long> t(2 * sz, LLONG_MAX);
    for (int i = 0; i < n; i++) cin >> t[sz + i]; for (int p = sz - 1; p >= 1; p--) t[p] = min(t[2*p], t[2*p+1]);
    while (q--) { int ty; cin >> ty; if (ty == 1) { int i; long long x; cin >> i >> x; int p = sz + i - 1; t[p] = x; for (p >>= 1; p; p >>= 1) t[p] = min(t[2*p], t[2*p+1]); }
        else { int l, r; cin >> l >> r; l += sz - 1; r += sz; long long res = LLONG_MAX; while (l < r) { if (l & 1) res = min(res, t[l++]); if (r & 1) res = min(res, t[--r]); l >>= 1; r >>= 1; } cout << res << "\n"; } }
}

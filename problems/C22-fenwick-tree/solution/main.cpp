#include <bits/stdc++.h>
using namespace std;
int n; vector<long long> bit;
void add(int i, long long d) { for (; i <= n; i += i & -i) bit[i] += d; }
long long sum(int i) { long long s = 0; for (; i > 0; i -= i & -i) s += bit[i]; return s; }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int q; cin >> n >> q; bit.assign(n + 1, 0); vector<long long> a(n + 1);
    for (int i = 1; i <= n; i++) { cin >> a[i]; add(i, a[i]); }
    while (q--) { int t; cin >> t; if (t == 1) { int i; long long x; cin >> i >> x; add(i, x - a[i]); a[i] = x; }
        else { int l, r; cin >> l >> r; cout << sum(r) - sum(l - 1) << "\n"; } }
}

#include <bits/stdc++.h>
using namespace std;
int n; vector<long long> sm, lz;
void app(int x, int lo, int hi, long long v) { sm[x] += v * (hi - lo + 1); lz[x] += v; }
void push(int x, int lo, int hi) { if (!lz[x]) return; int m = (lo + hi) / 2; app(2*x, lo, m, lz[x]); app(2*x+1, m+1, hi, lz[x]); lz[x] = 0; }
void upd(int x, int lo, int hi, int l, int r, long long v) { if (r < lo || hi < l) return; if (l <= lo && hi <= r) { app(x, lo, hi, v); return; }
    push(x, lo, hi); int m = (lo + hi) / 2; upd(2*x, lo, m, l, r, v); upd(2*x+1, m+1, hi, l, r, v); sm[x] = sm[2*x] + sm[2*x+1]; }
long long qry(int x, int lo, int hi, int l, int r) { if (r < lo || hi < l) return 0; if (l <= lo && hi <= r) return sm[x]; push(x, lo, hi); int m = (lo + hi) / 2; return qry(2*x, lo, m, l, r) + qry(2*x+1, m+1, hi, l, r); }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int q; cin >> n >> q; sm.assign(4 * n, 0); lz.assign(4 * n, 0);
    for (int i = 0; i < n; i++) { long long a; cin >> a; upd(1, 0, n - 1, i, i, a); }
    while (q--) { int t, l, r; cin >> t >> l >> r; l--; r--; if (t == 1) { long long x; cin >> x; upd(1, 0, n - 1, l, r, x); } else cout << qry(1, 0, n - 1, l, r) << "\n"; }
}

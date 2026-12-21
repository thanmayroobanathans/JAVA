#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, q; cin >> n >> q; vector<int> a(n); for (auto &x : a) cin >> x;
    vector<int> ql(q), qr(q), idx(q); for (int i = 0; i < q; i++) { cin >> ql[i] >> qr[i]; ql[i]--; qr[i]--; idx[i] = i; }
    int B = max(1, (int)(n / sqrt(q)));
    sort(idx.begin(), idx.end(), [&](int x, int y) { int bx = ql[x] / B, by = ql[y] / B; if (bx != by) return bx < by; return (bx & 1) ? qr[x] > qr[y] : qr[x] < qr[y]; });
    vector<int> cnt(1000001, 0), ans(q); int L = 0, R = -1, d = 0;
    for (int k : idx) { while (R < qr[k]) if (cnt[a[++R]]++ == 0) d++; while (L > ql[k]) if (cnt[a[--L]]++ == 0) d++;
        while (R > qr[k]) if (--cnt[a[R--]] == 0) d--; while (L < ql[k]) if (--cnt[a[L++]] == 0) d--; ans[k] = d; }
    for (int x : ans) cout << x << "\n";
}

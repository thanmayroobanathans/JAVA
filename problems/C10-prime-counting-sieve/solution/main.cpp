#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int q; cin >> q; vector<int> xs(q); int mx = 2; for (auto &x : xs) { cin >> x; mx = max(mx, x); }
    vector<char> comp(mx + 1, 0); vector<int> cnt(mx + 1, 0);
    for (long long p = 2; p * p <= mx; p++) if (!comp[p]) for (long long m = p * p; m <= mx; m += p) comp[m] = 1;
    for (int i = 2; i <= mx; i++) cnt[i] = cnt[i - 1] + !comp[i];
    for (int x : xs) cout << cnt[x] << "\n";
}

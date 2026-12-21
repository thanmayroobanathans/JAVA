#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, k; cin >> n >> k; vector<long long> x(n); for (auto &v : x) cin >> v; sort(x.begin(), x.end());
    long long lo = 0, hi = x[n - 1] - x[0] + 1;
    while (hi - lo > 1) { long long mid = (lo + hi) / 2; int placed = 1; long long last = x[0];
        for (int i = 1; i < n; i++) if (x[i] - last >= mid) { placed++; last = x[i]; }
        if (placed >= k) lo = mid; else hi = mid; }
    cout << lo << "\n";
}

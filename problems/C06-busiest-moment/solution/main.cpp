#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n; cin >> n; vector<long long> ev; ev.reserve(2 * n);
    for (int i = 0; i < n; i++) { long long s, e; cin >> s >> e; ev.push_back(s * 2); ev.push_back(e * 2 + 1); }
    sort(ev.begin(), ev.end());
    int cur = 0, best = 0;
    for (long long x : ev) { if ((x & 1) == 0) best = max(best, ++cur); else cur--; }
    cout << best << "\n";
}

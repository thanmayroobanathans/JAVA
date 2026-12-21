#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, q; cin >> n >> q; vector<int> a(n); for (auto &x : a) cin >> x;
    sort(a.begin(), a.end());
    while (q--) { int x; cin >> x; cout << (upper_bound(a.begin(), a.end(), x) - a.begin()) << "\n"; }
}

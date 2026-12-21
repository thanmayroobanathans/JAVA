#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n; cin >> n;
    vector<long long> a(n); long long total = 0;
    for (auto &x : a) { cin >> x; total += x; }
    long long left = 0; int cnt = 0;
    for (int i = 0; i + 1 < n; i++) { left += a[i]; if (2 * left == total) cnt++; }
    cout << cnt << "\n";
}

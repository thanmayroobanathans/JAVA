#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    const int MOD = 1000000007; int n, x; cin >> n >> x; vector<int> w(x + 1, 0); w[0] = 1;
    for (int i = 0; i < n; i++) { int c; cin >> c; for (int v = c; v <= x; v++) { w[v] += w[v - c]; if (w[v] >= MOD) w[v] -= MOD; } }
    cout << w[x] << "\n";
}

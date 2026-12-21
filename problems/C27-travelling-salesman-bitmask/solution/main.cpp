#include <bits/stdc++.h>
using namespace std;
int main() {
    int n; cin >> n; vector<vector<int>> d(n, vector<int>(n)); for (auto &r : d) for (auto &x : r) cin >> x;
    int full = (1 << n) - 1; const int INF = INT_MAX / 2; vector<vector<int>> dp(1 << n, vector<int>(n, INF)); dp[1][0] = 0;
    for (int mask = 1; mask <= full; mask += 2) for (int v = 0; v < n; v++) { int cur = dp[mask][v]; if (cur == INF) continue;
        for (int w = 0; w < n; w++) if (!(mask >> w & 1)) { int nm = mask | 1 << w; dp[nm][w] = min(dp[nm][w], cur + d[v][w]); } }
    int best = INF; for (int v = 1; v < n; v++) best = min(best, dp[full][v] + d[v][0]); cout << best << "\n";
}

#include <bits/stdc++.h>
using namespace std;
typedef array<array<long long,2>,2> M; const long long MOD = 1000000007LL;
M mul(const M &x, const M &y) { M z{}; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) z[i][j] = (x[i][0] * y[0][j] + x[i][1] * y[1][j]) % MOD; return z; }
int main() {
    int t; cin >> t;
    while (t--) { long long n; cin >> n; M r{{{1,0},{0,1}}}, b{{{1,1},{1,0}}}; while (n) { if (n & 1) r = mul(r, b); b = mul(b, b); n >>= 1; } cout << r[0][1] << "\n"; }
}

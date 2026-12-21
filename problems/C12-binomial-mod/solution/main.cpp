#include <bits/stdc++.h>
using namespace std;
const long long MOD = 1000000007LL;
long long pw(long long b, long long e) { long long r = 1; b %= MOD; while (e) { if (e & 1) r = r * b % MOD; b = b * b % MOD; e >>= 1; } return r; }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    const int N = 1000000; vector<long long> f(N + 1), inv(N + 1); f[0] = 1;
    for (int i = 1; i <= N; i++) f[i] = f[i - 1] * i % MOD;
    inv[N] = pw(f[N], MOD - 2); for (int i = N; i > 0; i--) inv[i - 1] = inv[i] * i % MOD;
    int q; cin >> q;
    while (q--) { int n, k; cin >> n >> k; cout << (k > n ? 0 : f[n] * inv[k] % MOD * inv[n - k] % MOD) << "\n"; }
}

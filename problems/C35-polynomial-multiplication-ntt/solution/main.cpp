#include <bits/stdc++.h>
using namespace std;
const long long MOD = 998244353, G = 3;
long long pw(long long b, long long e) { long long r = 1; b %= MOD; while (e) { if (e & 1) r = r * b % MOD; b = b * b % MOD; e >>= 1; } return r; }
void ntt(vector<long long> &a, bool inv) { int n = a.size();
    for (int i = 1, j = 0; i < n; i++) { int bit = n >> 1; for (; j & bit; bit >>= 1) j ^= bit; j ^= bit; if (i < j) swap(a[i], a[j]); }
    for (int len = 2; len <= n; len <<= 1) { long long w = pw(G, (MOD - 1) / len); if (inv) w = pw(w, MOD - 2);
        for (int i = 0; i < n; i += len) { long long wn = 1; for (int j = 0; j < len / 2; j++) { long long u = a[i+j], v = a[i+j+len/2] * wn % MOD;
            a[i+j] = (u + v) % MOD; a[i+j+len/2] = (u - v + MOD) % MOD; wn = wn * w % MOD; } } }
    if (inv) { long long ni = pw(n, MOD - 2); for (auto &x : a) x = x * ni % MOD; } }
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n, m; cin >> n >> m; int sz = 1; while (sz < n + m - 1) sz <<= 1; vector<long long> a(sz, 0), b(sz, 0);
    for (int i = 0; i < n; i++) cin >> a[i]; for (int i = 0; i < m; i++) cin >> b[i];
    ntt(a, false); ntt(b, false); for (int i = 0; i < sz; i++) a[i] = a[i] * b[i] % MOD; ntt(a, true);
    for (int i = 0; i < n + m - 1; i++) cout << a[i] << (i + 2 == n + m ? "\n" : " ");
}

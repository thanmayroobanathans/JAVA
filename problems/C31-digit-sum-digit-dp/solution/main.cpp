#include <bits/stdc++.h>
using namespace std;
long long fr[20][200];
long long cnt(long long x, int s) { string d = to_string(x); long long res = 0; int rem = s; int L = d.size();
    for (int i = 0; i < L; i++) { int left = L - 1 - i, cur = d[i] - '0'; for (int k = 0; k < cur && k <= rem; k++) res += fr[left][rem - k]; rem -= cur; if (rem < 0) return res; }
    return rem == 0 ? res + 1 : res; }
int main() {
    fr[0][0] = 1; for (int p = 1; p < 20; p++) for (int s = 0; s < 200; s++) for (int k = 0; k <= 9 && k <= s; k++) fr[p][s] += fr[p-1][s-k];
    int t; cin >> t; while (t--) { long long l, r; int s; cin >> l >> r >> s; cout << cnt(r, s) - (l == 0 ? 0 : cnt(l - 1, s)) << "\n"; }
}

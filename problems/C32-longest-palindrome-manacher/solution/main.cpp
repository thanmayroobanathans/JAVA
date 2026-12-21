#include <bits/stdc++.h>
using namespace std;
int main() {
    string s; cin >> s; int n = s.size(), m = 2 * n + 1; string t(m, '#'); for (int i = 0; i < n; i++) t[2 * i + 1] = s[i];
    vector<int> p(m, 0); int c = 0, r = 0, bl = 0, bs = 0;
    for (int i = 0; i < m; i++) { int k = i < r ? min(p[2 * c - i], r - i) : 1; while (i - k >= 0 && i + k < m && t[i - k] == t[i + k]) k++; p[i] = k;
        if (i + k > r) { c = i; r = i + k; } int len = k - 1, st = (i - k + 1) / 2; if (len > bl) { bl = len; bs = st; } }
    cout << s.substr(bs, bl) << "\n";
}

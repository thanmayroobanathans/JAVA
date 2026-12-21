#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int t; cin >> t;
    while (t--) { string s; cin >> s; int c[26] = {0}; for (char ch : s) c[ch - 'a']++; int odd = 0; for (int x : c) odd += x & 1; cout << (odd <= 1 ? "YES" : "NO") << "\n"; }
}

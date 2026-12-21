#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    string t, p; cin >> t >> p; string s = p + "#" + t; int n = s.size(), m = p.size(); vector<int> pi(n, 0); long long cnt = 0; long long first = -1;
    for (int i = 1; i < n; i++) { int k = pi[i - 1]; while (k > 0 && s[i] != s[k]) k = pi[k - 1]; if (s[i] == s[k]) k++; pi[i] = k;
        if (k == m) { cnt++; if (first == -1) first = i - 2 * m + 1; } }
    cout << cnt << " " << first << "\n";
}

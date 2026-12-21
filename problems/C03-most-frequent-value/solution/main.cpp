#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);
    int n; cin >> n; vector<int> a(n); for (auto &x : a) cin >> x;
    sort(a.begin(), a.end());
    int bestVal = a[0], bestCnt = 0;
    for (int i = 0; i < n;) { int j = i; while (j < n && a[j] == a[i]) j++; if (j - i > bestCnt) { bestCnt = j - i; bestVal = a[i]; } i = j; }
    cout << bestVal << " " << bestCnt << "\n";
}

#include <bits/stdc++.h>
using namespace std;
int n;
long long solve(int row, int cols, int d1, int d2) {
    if (row == n) return 1; long long cnt = 0; int full = (1 << n) - 1, fr = ~(cols | d1 | d2) & full;
    while (fr) { int bit = fr & -fr; fr -= bit; cnt += solve(row + 1, cols | bit, ((d1 | bit) << 1) & full, (d2 | bit) >> 1); }
    return cnt;
}
int main() { cin >> n; cout << solve(0, 0, 0, 0) << "\n"; }

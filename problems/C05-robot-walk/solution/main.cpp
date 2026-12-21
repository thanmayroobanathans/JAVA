#include <bits/stdc++.h>
using namespace std;
int main() {
    string s; cin >> s;
    long long x = 0, y = 0, OFF = 300000, W = 1000000;
    unordered_set<long long> seen; seen.reserve(s.size() * 2 + 2);
    seen.insert((x + OFF) * W + (y + OFF));
    for (char c : s) { if (c == 'U') y++; else if (c == 'D') y--; else if (c == 'L') x--; else x++; seen.insert((x + OFF) * W + (y + OFF)); }
    cout << x << " " << y << "\n" << seen.size() << "\n";
}

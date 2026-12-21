import sys
data = sys.stdin.read().split()
t, p = data[0], data[1]; s = p + "#" + t; n = len(s); m = len(p); pi = [0] * n; cnt = 0; first = -1
for i in range(1, n):
    k = pi[i - 1]
    while k > 0 and s[i] != s[k]: k = pi[k - 1]
    if s[i] == s[k]: k += 1
    pi[i] = k
    if k == m:
        cnt += 1
        if first == -1: first = i - 2 * m + 1
print(cnt, first)

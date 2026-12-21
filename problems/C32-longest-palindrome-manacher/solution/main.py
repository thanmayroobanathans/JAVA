import sys
s = sys.stdin.readline().strip(); n = len(s); m = 2 * n + 1
t = ['#'] * m
for i, ch in enumerate(s): t[2 * i + 1] = ch
p = [0] * m; c = r = bl = bs = 0
for i in range(m):
    k = min(p[2 * c - i], r - i) if i < r else 1
    while i - k >= 0 and i + k < m and t[i - k] == t[i + k]: k += 1
    p[i] = k
    if i + k > r: c = i; r = i + k
    if k - 1 > bl: bl = k - 1; bs = (i - k + 1) // 2
print(s[bs:bs + bl])

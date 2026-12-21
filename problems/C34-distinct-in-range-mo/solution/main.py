import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1]); a = list(map(int, data[2:2 + n]))
# Offline with a Fenwick tree: sort queries by r, keep only the last occurrence of each value.
qs = sorted(range(q), key=lambda i: int(data[3 + n + 2 * i]))
bit = [0] * (n + 1)
def add(i, v):
    while i <= n:
        bit[i] += v; i += i & -i
def ps(i):
    s = 0
    while i > 0:
        s += bit[i]; i -= i & -i
    return s
last = {}; ans = [0] * q; cur = 0
for k in qs:
    l = int(data[2 + n + 2 * k]); r = int(data[3 + n + 2 * k])
    while cur < r:
        cur += 1; v = a[cur - 1]
        if v in last: add(last[v], -1)
        last[v] = cur; add(cur, 1)
    ans[k] = ps(r) - ps(l - 1)
print("\n".join(map(str, ans)))

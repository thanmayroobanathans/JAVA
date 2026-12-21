import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1]); bit = [0] * (n + 1); a = [0] * (n + 1)
def add(i, d):
    while i <= n:
        bit[i] += d; i += i & -i
def pre(i):
    s = 0
    while i > 0:
        s += bit[i]; i -= i & -i
    return s
for i in range(1, n + 1):
    a[i] = int(data[1 + i]); add(i, a[i])
p = 2 + n; out = []
for _ in range(q):
    t = data[p]
    if t == b'1':
        i = int(data[p + 1]); x = int(data[p + 2]); add(i, x - a[i]); a[i] = x
    else:
        l = int(data[p + 1]); r = int(data[p + 2]); out.append(pre(r) - pre(l - 1))
    p += 3
print("\n".join(map(str, out)))

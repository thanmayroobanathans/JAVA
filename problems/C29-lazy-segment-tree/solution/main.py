import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1])
# Two Fenwick trees give range-add / range-sum in O(log n): a different technique, same answers.
b1 = [0] * (n + 2); b2 = [0] * (n + 2)
def add(b, i, v):
    while i <= n:
        b[i] += v; i += i & -i
def ps(b, i):
    s = 0
    while i > 0:
        s += b[i]; i -= i & -i
    return s
def range_add(l, r, v):
    add(b1, l, v); add(b1, r + 1, -v); add(b2, l, v * (l - 1)); add(b2, r + 1, -v * r)
def prefix(i):
    return ps(b1, i) * i - ps(b2, i)
for i in range(1, n + 1):
    range_add(i, i, int(data[1 + i]))
p = 2 + n; out = []
for _ in range(q):
    t = data[p]; l = int(data[p + 1]); r = int(data[p + 2])
    if t == b'1':
        range_add(l, r, int(data[p + 3])); p += 4
    else:
        out.append(prefix(r) - prefix(l - 1)); p += 3
print("\n".join(map(str, out)))

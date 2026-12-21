import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1]); sz = 1
while sz < n: sz <<= 1
INF = float('inf'); t = [INF] * (2 * sz)
for i in range(n): t[sz + i] = int(data[2 + i])
for p in range(sz - 1, 0, -1): t[p] = min(t[2 * p], t[2 * p + 1])
p0 = 2 + n; out = []
for _ in range(q):
    if data[p0] == b'1':
        p = sz + int(data[p0 + 1]) - 1; t[p] = int(data[p0 + 2]); p >>= 1
        while p:
            t[p] = min(t[2 * p], t[2 * p + 1]); p >>= 1
    else:
        l = sz + int(data[p0 + 1]) - 1; r = sz + int(data[p0 + 2]); res = INF
        while l < r:
            if l & 1: res = min(res, t[l]); l += 1
            if r & 1: r -= 1; res = min(res, t[r])
            l >>= 1; r >>= 1
        out.append(res)
    p0 += 3
print("\n".join(map(str, out)))

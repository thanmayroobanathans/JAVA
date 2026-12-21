import sys
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1])
e = sorted((int(data[4 + 3 * i]), int(data[2 + 3 * i]), int(data[3 + 3 * i])) for i in range(m))
p = list(range(n + 1))
def find(x):
    while p[x] != x:
        p[x] = p[p[x]]; x = p[x]
    return x
cost = used = 0
for w, a, b in e:
    a = find(a); b = find(b)
    if a != b:
        p[a] = b; cost += w; used += 1
print(cost if used == n - 1 else "IMPOSSIBLE")

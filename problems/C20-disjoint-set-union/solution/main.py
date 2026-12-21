import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1]); p = list(range(n + 1)); sz = [1] * (n + 1); groups = n; out = []
def find(x):
    while p[x] != x:
        p[x] = p[p[x]]; x = p[x]
    return x
i = 2
for _ in range(q):
    op = data[i]; a = find(int(data[i + 1])); b = find(int(data[i + 2])); i += 3
    if op == b'?': out.append("YES" if a == b else "NO")
    elif a != b:
        if sz[a] < sz[b]: a, b = b, a
        p[b] = a; sz[a] += sz[b]; groups -= 1
out.append(str(groups)); print("\n".join(out))

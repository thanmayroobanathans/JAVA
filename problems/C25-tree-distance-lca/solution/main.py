import sys
data = sys.stdin.buffer.read().split()
n, q = int(data[0]), int(data[1]); adj = [[] for _ in range(n + 1)]; p = 2
for _ in range(n - 1):
    a = int(data[p]); b = int(data[p + 1]); p += 2; adj[a].append(b); adj[b].append(a)
LOG = max(1, (n - 1).bit_length())
up0 = [1] * (n + 1); depth = [0] * (n + 1); seen = [False] * (n + 1); order = [1]; seen[1] = True
for u in order:
    for v in adj[u]:
        if not seen[v]:
            seen[v] = True; depth[v] = depth[u] + 1; up0[v] = u; order.append(v)
up = [up0]
for k in range(1, LOG + 1):
    prev = up[-1]; up.append([prev[prev[v]] for v in range(n + 1)])
out = []
for _ in range(q):
    u = int(data[p]); v = int(data[p + 1]); p += 2; a, b = u, v
    if depth[a] < depth[b]: a, b = b, a
    diff = depth[a] - depth[b]; k = 0
    while diff:
        if diff & 1: a = up[k][a]
        diff >>= 1; k += 1
    if a != b:
        for k in range(LOG, -1, -1):
            if up[k][a] != up[k][b]: a = up[k][a]; b = up[k][b]
        a = up[0][a]
    out.append(depth[u] + depth[v] - 2 * depth[a])
print("\n".join(map(str, out)))

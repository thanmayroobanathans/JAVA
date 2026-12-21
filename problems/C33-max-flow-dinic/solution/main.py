import sys
from collections import deque
sys.setrecursionlimit(10000)
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1]); to = []; cap = []; g = [[] for _ in range(n + 1)]
for i in range(m):
    a, b, c = int(data[2 + 3 * i]), int(data[3 + 3 * i]), int(data[4 + 3 * i])
    g[a].append(len(to)); to.append(b); cap.append(c)
    g[b].append(len(to)); to.append(a); cap.append(0)
def bfs():
    lvl = [-1] * (n + 1); lvl[1] = 0; q = deque([1])
    while q:
        u = q.popleft()
        for e in g[u]:
            if cap[e] > 0 and lvl[to[e]] < 0:
                lvl[to[e]] = lvl[u] + 1; q.append(to[e])
    return lvl
def dfs(u, f, lvl, it):
    if u == n: return f
    while it[u] < len(g[u]):
        e = g[u][it[u]]; v = to[e]
        if cap[e] > 0 and lvl[v] == lvl[u] + 1:
            d = dfs(v, min(f, cap[e]), lvl, it)
            if d > 0:
                cap[e] -= d; cap[e ^ 1] += d; return d
        it[u] += 1
    return 0
flow = 0
while True:
    lvl = bfs()
    if lvl[n] < 0: break
    it = [0] * (n + 1)
    while True:
        f = dfs(1, float('inf'), lvl, it)
        if f == 0: break
        flow += f
print(flow)

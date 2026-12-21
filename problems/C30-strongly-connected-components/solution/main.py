import sys
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1]); g = [[] for _ in range(n + 1)]; rg = [[] for _ in range(n + 1)]
for i in range(m):
    a = int(data[2 + 2 * i]); b = int(data[3 + 2 * i]); g[a].append(b); rg[b].append(a)
order = []; it = [0] * (n + 1); seen = [False] * (n + 1)
for s in range(1, n + 1):
    if seen[s]: continue
    st = [s]; seen[s] = True
    while st:
        u = st[-1]
        if it[u] < len(g[u]):
            v = g[u][it[u]]; it[u] += 1
            if not seen[v]:
                seen[v] = True; st.append(v)
        else:
            order.append(u); st.pop()
comp = [-1] * (n + 1); comps = largest = 0
for s in reversed(order):
    if comp[s] != -1: continue
    st = [s]; comp[s] = comps; size = 0
    while st:
        u = st.pop(); size += 1
        for v in rg[u]:
            if comp[v] == -1:
                comp[v] = comps; st.append(v)
    comps += 1; largest = max(largest, size)
print(comps, largest)

import sys
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1]); adj = [[] for _ in range(n + 1)]
for i in range(m):
    a = int(data[2 + 2 * i]); b = int(data[3 + 2 * i]); adj[a].append(b); adj[b].append(a)
seen = [False] * (n + 1); groups = largest = 0
for s in range(1, n + 1):
    if seen[s]: continue
    groups += 1; size = 0; st = [s]; seen[s] = True
    while st:
        u = st.pop(); size += 1
        for v in adj[u]:
            if not seen[v]:
                seen[v] = True; st.append(v)
    largest = max(largest, size)
print(groups, largest)

import sys, heapq
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1]); adj = [[] for _ in range(n + 1)]
for i in range(m):
    a, b, w = int(data[2 + 3 * i]), int(data[3 + 3 * i]), int(data[4 + 3 * i]); adj[a].append((b, w))
INF = float('inf'); d = [INF] * (n + 1); d[1] = 0; pq = [(0, 1)]
while pq:
    du, u = heapq.heappop(pq)
    if du != d[u]: continue
    for v, w in adj[u]:
        if du + w < d[v]:
            d[v] = du + w; heapq.heappush(pq, (d[v], v))
print(" ".join(str(-1 if x == INF else x) for x in d[1:]))

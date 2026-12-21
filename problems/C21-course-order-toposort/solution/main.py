import sys, heapq
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1]); adj = [[] for _ in range(n + 1)]; indeg = [0] * (n + 1)
for i in range(m):
    a = int(data[2 + 2 * i]); b = int(data[3 + 2 * i]); adj[a].append(b); indeg[b] += 1
pq = [i for i in range(1, n + 1) if indeg[i] == 0]; heapq.heapify(pq); order = []
while pq:
    u = heapq.heappop(pq); order.append(u)
    for v in adj[u]:
        indeg[v] -= 1
        if indeg[v] == 0: heapq.heappush(pq, v)
print(" ".join(map(str, order)) if len(order) == n else "IMPOSSIBLE")

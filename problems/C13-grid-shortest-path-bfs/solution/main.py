import sys
from collections import deque
data = sys.stdin.buffer.read().split()
h, w = int(data[0]), int(data[1]); g = [row.decode() for row in data[2:2 + h]]
s = e = -1
for r in range(h):
    for c in range(w):
        if g[r][c] == 'S': s = r * w + c
        elif g[r][c] == 'E': e = r * w + c
dist = [-1] * (h * w); dist[s] = 0; dq = deque([s])
while dq:
    cur = dq.popleft(); r, c = divmod(cur, w)
    for nr, nc in ((r - 1, c), (r + 1, c), (r, c - 1), (r, c + 1)):
        if 0 <= nr < h and 0 <= nc < w and g[nr][nc] != '#':
            i = nr * w + nc
            if dist[i] == -1:
                dist[i] = dist[cur] + 1; dq.append(i)
print(dist[e])

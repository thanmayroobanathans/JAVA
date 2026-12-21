import sys
data = list(map(int, sys.stdin.buffer.read().split()))
n = data[0]; d = [data[1 + i * n:1 + (i + 1) * n] for i in range(n)]
full = (1 << n) - 1; INF = float('inf'); dp = [[INF] * n for _ in range(1 << n)]; dp[1][0] = 0
for mask in range(1, full + 1, 2):
    row = dp[mask]
    for v in range(n):
        cur = row[v]
        if cur == INF: continue
        dv = d[v]
        for w in range(n):
            if not mask >> w & 1:
                nm = mask | 1 << w; c = cur + dv[w]
                if c < dp[nm][w]: dp[nm][w] = c
print(min(dp[full][v] + d[v][0] for v in range(1, n)))

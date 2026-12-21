import sys
MOD = 10**9 + 7
data = sys.stdin.buffer.read().split()
n, x = int(data[0]), int(data[1]); w = [0] * (x + 1); w[0] = 1
for c in map(int, data[2:2 + n]):
    for v in range(c, x + 1):
        w[v] = (w[v] + w[v - c]) % MOD
print(w[x])

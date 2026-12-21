import sys
data = sys.stdin.buffer.read().split()
n, W = int(data[0]), int(data[1]); b = [0] * (W + 1)
for i in range(n):
    w = int(data[2 + 2 * i]); v = int(data[3 + 2 * i])
    for c in range(W, w - 1, -1):
        if b[c - w] + v > b[c]: b[c] = b[c - w] + v
print(b[W])

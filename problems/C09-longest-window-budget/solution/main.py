import sys
data = sys.stdin.buffer.read().split()
n, s = int(data[0]), int(data[1]); a = list(map(int, data[2:2 + n]))
total = 0; best = 0; l = 0
for r in range(n):
    total += a[r]
    while total > s:
        total -= a[l]; l += 1
    best = max(best, r - l + 1)
print(best)

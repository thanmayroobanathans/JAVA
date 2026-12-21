import sys
data = sys.stdin.buffer.read().split()
n, k = int(data[0]), int(data[1]); x = sorted(map(int, data[2:2 + n]))
lo, hi = 0, x[-1] - x[0] + 1
while hi - lo > 1:
    mid = (lo + hi) // 2; placed = 1; last = x[0]
    for v in x[1:]:
        if v - last >= mid:
            placed += 1; last = v
    if placed >= k: lo = mid
    else: hi = mid
print(lo)

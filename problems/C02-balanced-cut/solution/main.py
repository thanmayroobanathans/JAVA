import sys
data = sys.stdin.buffer.read().split()
n = int(data[0]); a = list(map(int, data[1:1 + n]))
total = sum(a); left = 0; cnt = 0
for i in range(n - 1):
    left += a[i]
    if 2 * left == total:
        cnt += 1
print(cnt)

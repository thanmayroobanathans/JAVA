import sys
from bisect import bisect_left
data = sys.stdin.buffer.read().split()
n = int(data[0]); t = []
for x in map(int, data[1:1 + n]):
    i = bisect_left(t, x)
    if i == len(t): t.append(x)
    else: t[i] = x
print(len(t))

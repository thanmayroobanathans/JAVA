import sys
from collections import Counter
data = sys.stdin.buffer.read().split()
n = int(data[0]); c = Counter(map(int, data[1:1 + n]))
best = max(c.values())
print(min(v for v, k in c.items() if k == best), best)

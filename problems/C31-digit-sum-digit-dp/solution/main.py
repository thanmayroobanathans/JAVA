import sys
from functools import lru_cache
@lru_cache(maxsize=None)
def free(p, s):
    if p == 0: return 1 if s == 0 else 0
    return sum(free(p - 1, s - d) for d in range(10) if d <= s)
def count(x, s):
    if x < 0: return 0
    dg = str(x); res = 0; rem = s
    for i, ch in enumerate(dg):
        left = len(dg) - 1 - i; cur = int(ch)
        for d in range(min(cur, rem + 1)):
            res += free(left, rem - d)
        rem -= cur
        if rem < 0: return res
    return res + 1 if rem == 0 else res
data = sys.stdin.read().split(); t = int(data[0]); out = []
for i in range(t):
    l, r, s = int(data[1 + 3 * i]), int(data[2 + 3 * i]), int(data[3 + 3 * i])
    out.append(count(r, s) - count(l - 1, s))
print("\n".join(map(str, out)))

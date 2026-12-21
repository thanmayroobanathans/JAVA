import sys
data = sys.stdin.buffer.read().split()
n = int(data[0]); ev = []
for i in range(n):
    s = int(data[1 + 2 * i]); e = int(data[2 + 2 * i])
    ev.append(s * 2); ev.append(e * 2 + 1)
ev.sort(); cur = best = 0
for x in ev:
    if x & 1 == 0:
        cur += 1; best = max(best, cur)
    else:
        cur -= 1
print(best)

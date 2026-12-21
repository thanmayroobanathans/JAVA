import sys
s = sys.stdin.readline().strip()
x = y = 0
seen = {(0, 0)}
step = {'U': (0, 1), 'D': (0, -1), 'L': (-1, 0), 'R': (1, 0)}
for c in s:
    dx, dy = step[c]; x += dx; y += dy; seen.add((x, y))
print(x, y)
print(len(seen))

import sys
MOD = 10**9 + 7
def mul(x, y):
    return [[(x[0][0]*y[0][0] + x[0][1]*y[1][0]) % MOD, (x[0][0]*y[0][1] + x[0][1]*y[1][1]) % MOD],
            [(x[1][0]*y[0][0] + x[1][1]*y[1][0]) % MOD, (x[1][0]*y[0][1] + x[1][1]*y[1][1]) % MOD]]
data = sys.stdin.buffer.read().split(); out = []
for s in data[1:1 + int(data[0])]:
    n = int(s); r = [[1, 0], [0, 1]]; b = [[1, 1], [1, 0]]
    while n:
        if n & 1: r = mul(r, b)
        b = mul(b, b); n >>= 1
    out.append(r[0][1])
print("\n".join(map(str, out)))

import sys
n = int(sys.stdin.read())
full = (1 << n) - 1
def solve(row, cols, d1, d2):
    if row == n: return 1
    cnt = 0; fr = ~(cols | d1 | d2) & full
    while fr:
        bit = fr & -fr; fr -= bit
        cnt += solve(row + 1, cols | bit, ((d1 | bit) << 1) & full, (d2 | bit) >> 1)
    return cnt
print(solve(0, 0, 0, 0))

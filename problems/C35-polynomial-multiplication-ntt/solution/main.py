import sys
MOD = 998244353
data = sys.stdin.buffer.read().split()
n, m = int(data[0]), int(data[1])
a = data[2:2 + n]; b = data[2 + n:2 + n + m]
# Kronecker substitution: each product coefficient is < min(n,m) * MOD^2 < 2^77, so 80-bit slots never overlap.
SH = 80
def pack(cs):
    return int(b"".join(int(c).to_bytes(10, "little") for c in cs)[::-1].hex() or "0", 16)
prod = pack(a) * pack(b)
raw = prod.to_bytes((n + m - 1) * 10 + 10, "little")
out = [str(int.from_bytes(raw[i * 10:(i + 1) * 10], "little") % MOD) for i in range(n + m - 1)]
print(" ".join(out))

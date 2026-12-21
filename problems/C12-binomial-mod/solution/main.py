import sys
MOD = 10**9 + 7
data = sys.stdin.buffer.read().split()
q = int(data[0]); qs = [(int(data[1 + 2 * i]), int(data[2 + 2 * i])) for i in range(q)]
N = max([1] + [n for n, _ in qs])
f = [1] * (N + 1)
for i in range(1, N + 1): f[i] = f[i - 1] * i % MOD
inv = [1] * (N + 1); inv[N] = pow(f[N], MOD - 2, MOD)
for i in range(N, 0, -1): inv[i - 1] = inv[i] * i % MOD
print("\n".join(str(0 if k > n else f[n] * inv[k] % MOD * inv[n - k] % MOD) for n, k in qs))

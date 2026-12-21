import sys
data = sys.stdin.buffer.read().split()
q = int(data[0]); xs = list(map(int, data[1:1 + q])); mx = max(2, max(xs))
sieve = bytearray([1]) * (mx + 1); sieve[0] = sieve[1] = 0
p = 2
while p * p <= mx:
    if sieve[p]:
        sieve[p * p::p] = bytearray(len(range(p * p, mx + 1, p)))
    p += 1
cnt = [0] * (mx + 1); c = 0
for i in range(mx + 1):
    c += sieve[i]; cnt[i] = c
print("\n".join(str(cnt[x]) for x in xs))

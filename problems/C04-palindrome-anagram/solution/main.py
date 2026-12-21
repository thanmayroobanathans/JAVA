import sys
data = sys.stdin.buffer.read().split()
t = int(data[0]); out = []
for w in data[1:1 + t]:
    odd = sum(1 for ch in set(w) if w.count(ch) % 2)
    out.append("YES" if odd <= 1 else "NO")
print("\n".join(out))

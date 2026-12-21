---
title: Road to tourist 0: How Competitive Programming Works
co: 0
chapter: Road to tourist · start here
pages: -
practice: C01, C02
---
## The goal, honestly

Gennady Korotkevich (**tourist**) has been at or near the very top of the competitive-programming world rankings for well over a decade. Nobody gets there by reading: top competitors have solved **thousands** of problems and taken part in hundreds of contests. This track gives you the map and the first ~35 problems of the climb. The other few thousand come from real contests.

Ratings below follow Codeforces' colour tiers, the standard scale:

| Tier | Rating | What it roughly means |
|---|---|---|
| ⬜ Newbie | < 1200 | You can implement what you're told |
| 🟩 Pupil | 1200–1399 | Sorting, binary search, prefix sums, simple greedy |
| 🟦 Specialist | 1400–1599 | Classic techniques: BFS/DFS, basic DP, number theory |
| 🔵 Expert | 1600–1899 | Standard algorithms quickly and correctly under time pressure |
| 🟪 Candidate Master | 1900–2099 | Data structures, harder DP, real problem-solving insight |
| 🟧 Master | 2100–2399 | Advanced techniques + strong proofs/observations |
| 🟥 Grandmaster | 2400–2999 | Hard problems fast; rare techniques on demand |
| 🟥⬛ Legendary GM | 3000+ | The world's best few hundred. tourist lives far above this line |

## How a problem is judged

1. Read input from **standard input**, write the answer to **standard output**, in exactly the stated format.
2. Your program runs on hidden tests with a **time limit** (usually 1–2 s) and memory limit (usually 256 MB).
3. Verdicts: **AC** accepted · **WA** wrong answer · **TLE** time limit · **RE** runtime error · **MLE** memory.

**The 10⁸ rule:** a judge does roughly 10⁸ simple operations per second. Read the constraints *first* and pick the complexity:

| N up to | Aim for |
|---|---|
| 10–12 | O(N!) brute force |
| 20 | O(2ᴺ · N) bitmasks |
| 500 | O(N³) |
| 5 000 | O(N²) |
| 10⁵–10⁶ | O(N log N) or O(N) |
| 10¹⁸ | O(log N) or O(1): math, binary search, matrix power |

## Templates in all three languages

**Java:** fast input + buffered output (every C-problem starter has this):
```java
static FastReader in = new FastReader(System.in);
static PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
// ... read with in.nextInt(), write with out.println(x), and out.flush() at the end
```

**C++:**
```cpp
#include <bits/stdc++.h>
using namespace std;
int main() {
    ios::sync_with_stdio(false); cin.tie(nullptr);   // makes cin/cout fast
    int n; cin >> n;
    long long sum = 0;
    for (int i = 0; i < n; i++) { long long x; cin >> x; sum += x; }
    cout << sum << "\n";                               // "\n", not endl (endl flushes)
}
```

**Python:**
```python
import sys
data = sys.stdin.buffer.read().split()   # read everything at once
n = int(data[0])
print(sum(map(int, data[1:1 + n])))
```

## Which language?

| | Java | C++ | Python |
|---|---|---|---|
| Speed | fast (JIT), slow start | fastest | 10–50× slower |
| Big integers | `BigInteger` | none built in | free |
| Pitfalls | `Scanner` is slow; recursion depth; sorting `int[]` can be hacked to O(N²) | overflow, undefined behaviour | TLE on heavy loops |
| Who uses it | many strong competitors | almost all top competitors, tourist included | great for math / quick tasks |

**Advice:** start in **Java** (you're learning it for your course and it's fully fine up to high ratings), pick up **C++** once you reach Specialist/Expert, and use **Python** for quick scripts, brute forces and big-number maths. Every problem on this site has a reference solution in all three, so read them side by side.

## How to practise (this matters more than anything else)

1. **Solve problems slightly above your level** (+100 to +300 rating). Too easy teaches nothing; too hard teaches despair.
2. **Time-box:** 30–60 minutes of real thinking, *then* read hints/editorial, then **re-implement from scratch** without looking.
3. **Do live contests** (Codeforces Div. 2/3/4, AtCoder Beginner Contest) every week and **upsolve**: after the contest, solve the problems you missed.
4. **Stress test** when stuck on WA: write a brute force, a random generator, and compare outputs in a loop (`judge/Harness.java build --verify` does exactly this for the site's problems).
5. Keep a notebook of mistakes (overflow, off-by-one, missing edge case). The same bugs come back.

## Running C++ and Python solutions locally

The website judge runs Java in your browser. For C++ and Python, use the command-line judge (needs `g++` / `python3` installed):
```bash
java judge/Harness.java cli C07 my_solution.cpp
java judge/Harness.java cli C07 my_solution.py
```

## Outside resources (free)

- **Codeforces** (codeforces.com): contests 2–3×/week, rated ladder, problem archive filterable by rating and tag.
- **AtCoder** (atcoder.jp): very clean Beginner Contests every weekend; excellent for fundamentals.
- **CSES Problem Set** (cses.fi/problemset): 300 classic problems grouped by technique; a perfect checklist.
- **USACO Guide** (usaco.guide): a structured curriculum from Bronze to Platinum with explanations in Java, C++ and Python.
- **cp-algorithms** (cp-algorithms.com): the reference encyclopedia of algorithms.
- **Competitive Programmer's Handbook** by Antti Laaksonen (free PDF on cses.fi/book): the best single book for Newbie → Expert.

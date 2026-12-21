# ☕ JAVA Arena

A LeetCode-style practice site for **Problem Solving using Java**, built from the course lab syllabus and the book *Learning Java, 5th Edition* (Loy, Niemeyer & Leuck, O'Reilly).

**Live site:** https://thanmayroobanathans.github.io/JAVA/

- **42 problems**: all 22 lab-sheet problems (modules M1–M15) plus 20 extras from the book's chapters, tagged by Course Outcome (CO1–CO3), difficulty and topic.
- **Real judge in the browser**: *Run* checks the sample cases; *Submit* runs every hidden test. Your code is compiled by `javac` and executed by a JVM that runs inside the browser tab ([CheerpJ](https://cheerpj.com)), so nothing is uploaded anywhere.
- **14 study lessons** (`learn/`), one per topic, with book page references, pitfalls and self-check questions.
- **Study plan**: a 12-week path through lessons and problems.
- **🏆 Road to tourist**: a competitive-programming ladder from Newbie to Legendary Grandmaster, with 9 lessons and 35 judged problems (C01–C35: fast I/O, binary search, DP, graphs, segment trees, LCA, flows, Mo's, NTT…). Every one has reference solutions in **Java, C++ and Python**, verified to agree on every test.
- Hints, editorials, reference solutions, submission history, streaks, progress export/import.

| Course Outcome | What it covers | Problems |
|---|---|---|
| **CO1** | Fundamentals, classes, objects, inheritance, polymorphism | P01–P11, P23–P28, P37–P38 |
| **CO2** | Exception handling, threads, file I/O, serialization | P12–P19, P30–P31, P39–P41 |
| **CO3** | Collections (List, Map, Set, Queue) and generics | P20–P22, P29, P32–P36, P42 |

## Judge on your own computer

Any JDK 11+ works:

```bash
git clone https://github.com/thanmayroobanathans/JAVA && cd JAVA
# solve problems/P01-financing-interest/Main.java, then:
java judge/Harness.java cli P01
# → Accepted  6/6 tests passed
java judge/Harness.java cli P14 path/to/MyMain.java   # judge any file
java judge/Harness.java cli P14 --solution            # check the reference solution
java judge/Harness.java cli C07 my_solution.cpp       # C++ (needs g++)
java judge/Harness.java cli C07 my_solution.py        # Python (needs python3)
java judge/Harness.java build --verify                # rebuild + check Java/C++/Python agree
```

## Repository layout

```
index.html  problem.html  learn.html  plan.html  cp.html   the website (GitHub Pages, no build step)
assets/                                           CSS + JS (runner.js = in-browser judge)
problems/P01-…/README.md                          statement, hints, editorial (front matter = metadata)
problems/P01-…/Main.java                          starter code
problems/P01-…/solution/Main.java                 reference solution (C problems also have main.cpp, main.py)
problems/P01-…/tests/N.in, N.out                  test cases
learn/NN-*.md                                     study notes
judge/Harness.java                                the judge (browser + CLI + build)
runner/tools.jar, runner/harness-v4.jar              javac 8 and the compiled judge for the browser
data/problems.js, data/lessons.js                 generated: do not edit
```

## Adding a problem

1. Copy a folder in `problems/`, edit `README.md`, `Main.java`, `solution/Main.java` and the `tests/*.in` files.
2. Run `java judge/Harness.java build`. It runs the reference solution to create every `.out` file and regenerates `data/`.
3. Commit and push.

If you change `judge/Harness.java`, rebuild the browser jar:

```bash
javac --release 8 -d /tmp/h judge/Harness.java && jar cf runner/harness-v4.jar -C /tmp/h .
```

## Notes

- The in-browser compiler is **javac 8**, so stick to Java 8 syntax on the site (no `var`, records, text blocks or switch expressions). Lambdas, streams and try-with-resources all work. The CLI judge uses whatever JDK you have.
- Use `public class Main` with `public static void main(String[] args)`; other classes go in the same file without `public`.
- Progress lives in your browser's localStorage. Use *Export progress* on the home page to back it up or move it to another device.

*Learning Java* is © O'Reilly Media; the study notes here are original summaries with page references, not excerpts. `runner/tools.jar` is the OpenJDK 8 compiler (GPLv2 with Classpath Exception), taken from [leaningtech/javafiddle](https://github.com/leaningtech/javafiddle).

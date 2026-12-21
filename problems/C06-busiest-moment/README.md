---
id: C06
title: Busiest Moment (Sweep Line)
difficulty: Easy
co: 0
module: Road to tourist · Pupil
tags: Sorting, Sweep line, Greedy
book: Road to tourist lesson: 22-cp-pupil
samples: 2
tier: 1
rating: 1200
limit: 1500
---
# Busiest Moment (Sweep Line)

`N` people use a lab. Person `i` is inside during the closed time interval `[s_i, e_i]`. What is the **maximum number of people inside at the same moment**?

If one person leaves at time `t` and another arrives at time `t`, they **are** both inside at `t` (intervals are closed).

## Input
- Line 1: `N` (1 ≤ N ≤ 100 000)
- Next `N` lines: `s_i e_i` (0 ≤ s_i ≤ e_i ≤ 10^9)

## Output
The maximum overlap.

## Hints

- Turn each interval into two events: +1 at `s`, −1 just after `e`.
- Sort events by time; at equal times, process arrivals (+1) before departures (−1) because the intervals are closed.

## Editorial

The **sweep line**: create `2N` events, sort, and keep a running counter. The tie rule decides correctness: with closed intervals, an arrival at `t` and a departure at `t` overlap, so arrivals must come first. Encode an event as one `long` (`time*2 + type`, type 0 = arrive, 1 = leave) and sort a primitive array. Fast and no comparator needed.

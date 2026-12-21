---
id: P34
title: Ticket Counter Simulation (Queue)
difficulty: Medium
co: 3
module: B · Book: Collections & Generics
tags: Queue, LinkedList, offer/poll
book: Ch 7 · Collection Types (p.199)
samples: 1
---
# Ticket Counter Simulation (Queue)

Simulate a ticket counter with a `Queue<String>`:

- `JOIN name`: the person joins the back of the queue. Print `<name> joined (queue size <n>)`.
- `SERVE`: serve the person at the front. Print `Served <name>`, or `No one to serve` if empty.
- `PEEK`: print `Next: <name>` or `Queue is empty`.

At the end print `Remaining: ` followed by the names in queue order separated by `, ` (or `none`).

## Input Format
- Line 1: `N`
- Next `N` lines: commands

## Hints

- `Queue<String> q = new LinkedList<>();`
- `poll()` and `peek()` return `null` when empty instead of throwing. Perfect here.

## Editorial

`offer`/`poll`/`peek` are the "polite" queue methods: they return `false`/`null` instead of throwing (book p.199). Iterating a `Queue` visits elements head to tail, which gives the remaining order directly.

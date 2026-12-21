---
title: The Collections Framework: List, Set, Queue, Map
co: 3
chapter: Ch 7 Collections and Generics
pages: 197–203, 216–221
practice: P21, P22, P32, P33, P34, P35
---
## The family tree (p.197–201)

```
Iterable
└── Collection
    ├── List   ordered, index-based, duplicates OK    ArrayList, LinkedList
    ├── Set    no duplicates                          HashSet, LinkedHashSet, TreeSet
    └── Queue  head/tail processing                   LinkedList, ArrayDeque, PriorityQueue
Map (NOT a Collection)  key → value                   HashMap, LinkedHashMap, TreeMap
```

Program to the **interface**, choose the implementation once:
```java
List<String> names = new ArrayList<>();
Map<String, List<Double>> temps = new HashMap<>();
```

## List
```java
names.add("Asha");          // append
names.add(0, "Ravi");       // insert at index
names.get(1); names.set(1, "Meena"); names.remove(0); names.size();
names.contains("Asha"); names.indexOf("Asha");
```
`ArrayList`: fast random access. `LinkedList`: fast insert/remove at the ends.

## Set
`add` returns `false` for a duplicate (p.199).
- `HashSet`: fastest, **no order**
- `LinkedHashSet`: insertion order
- `TreeSet`: sorted (also `first()`, `last()`, `headSet`, `tailSet`)

## Queue (p.200)
| throws on failure | returns special value |
|---|---|
| `add(e)` | `offer(e)` → false |
| `remove()` | `poll()` → null |
| `element()` | `peek()` → null |

`ArrayDeque` also works as a fast **stack**: `push`, `pop`, `peek`.

## Map (p.201)
```java
Map<String, Integer> freq = new HashMap<>();
freq.put("java", 1);                         // replaces & returns old value
freq.get("java");                            // null if absent
freq.getOrDefault("x", 0);
freq.merge(word, 1, Integer::sum);           // counting in one line
freq.computeIfAbsent(city, k -> new ArrayList<>()).add(t);  // multimap pattern
for (Map.Entry<String, Integer> e : freq.entrySet()) { e.getKey(); e.getValue(); }
freq.keySet(); freq.values();
```
`HashMap`: no order · `LinkedHashMap`: insertion order · `TreeMap`: sorted by key.

## Iterating (p.217)
```java
for (String s : names) ...                    // enhanced for (any Iterable)
Iterator<String> it = names.iterator();
while (it.hasNext()) if (it.next().isEmpty()) it.remove();  // the ONLY safe way to remove while looping
```
Removing from a list inside a for-each throws `ConcurrentModificationException`.

## Sorting (p.218)
```java
Collections.sort(list);                             // natural order (Comparable)
list.sort(Comparator.comparing(Student::getName));  // Java 8
list.sort((a, b) -> Double.compare(b.cgpa, a.cgpa));// custom, descending
```
- `Comparable<T>`: *the* natural order, method `compareTo`, inside the class.
- `Comparator<T>`: *an* order, method `compare`, outside the class, as many as you like.

## Converting (p.216)
`list.toArray(new String[0])`, `Arrays.asList(arr)` (fixed-size view!), `new ArrayList<>(Arrays.asList(arr))` (real list).

## Self-check
- Which Set keeps insertion order?
- Why doesn't `Map` extend `Collection`? (Book: it has two sets of things, keys and values, so a single `iterator()` makes no sense.)
- How do you count word frequencies in one line per word?

# Learning

Java practice project: small, runnable examples grouped by topic. Each class has its own `main`.

## Requirements

- JDK 21
- Maven 3.9+

## Build and run

```bash
mvn compile
java -cp target/classes org.learn.strings.StringTest
```

## Packages (`src/main/java/org/learn`)

| Package | Contents |
|---|---|
| `dsa` | `FirstUniqueTransaction` (+ `LinkedHashMap` variant), `LongestNonRepeatingTransactionSequence`, `MinimumSalary` (+ brute-force variant), `ShortestPathBetweenAllAccounts` (Floyd–Warshall) |
| `strings` | `StringTest` (string pool / `intern`), `MessageFiltering` (+ `StringBuilder` variant) |
| `concurrency` | `Concurrency` (odd/even printing with `ReentrantLock`), `EvenOddProblem`, `Basic` (`ConcurrentHashMap`) |
| `collections` | Mutable keys in `HashMap` (`MutableKeyInHashMap`, `MutableKeyPutAndGet`, `Emp`), `TopNWithPriorityQueue` |
| `stream` | Stream API revision: `questions` (exercises) and `answers` (solutions), using `StreamItem` |

Alternative solutions to the same problem live in separate classes named after the approach, e.g. `MinimumSalaryBruteForce`.

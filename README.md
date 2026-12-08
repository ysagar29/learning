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

## Layout (`src/main/java/org/learn`)

Every topic package has the same two sub-packages, as in `stream`:

- `questions`: problem statement, example input/expected output and a stub to implement (stubs return `null`/`0`, so they compile and run but give no real answer).
- `answers`: working solutions, including alternative approaches named after the approach (e.g. `MinimumSalaryBruteForce`).

| Package | Topics |
|---|---|
| `dsa` | first unique transaction (+ `LinkedHashMap` variant), longest non-repeating sequence, minimum salary (+ brute force), shortest paths (Floyd-Warshall) |
| `strings` | string pool / `intern` demo (`StringTest`), message filtering (+ `StringBuilder` variant) |
| `concurrency` | odd/even printing with `ReentrantLock` and with wait/notify, `ConcurrentHashMap` demo |
| `collections` | mutable keys in `HashMap`, smallest-N with `PriorityQueue` |
| `stream` | Stream API revision, levels 1-3 |
| `leetcode` | 23 favourite LeetCode problems (Two Sum, LRU Cache, Number of Islands, Cheapest Flights Within K Stops, ...), one class per problem named after its title; the class comment has the problem number, difficulty, link and topics |

## Tests

```bash
mvn test
```

JUnit 5 tests mirror the `answers` packages under `src/test/java`. Demo classes with only a `main` are tested by capturing `System.out` (`org.learn.testutil.Console`).

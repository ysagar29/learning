package org.learn.concurrency.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import java.time.Duration;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;
import org.learn.testutil.Console;

class ConcurrencyTest {

    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    @Test
    void lockAndConditionPrintsOneToTenInOrder() {
        List<String> lines = assertTimeoutPreemptively(TIMEOUT,
                () -> Console.captureLines(() -> Concurrency.main(new String[0])));
        assertEquals(IntStream.rangeClosed(1, 10).mapToObj(String::valueOf).toList(), lines);
    }

    @Test
    void waitNotifyAlternatesOddAndEvenPrinters() {
        List<String> lines = assertTimeoutPreemptively(TIMEOUT,
                () -> Console.captureLines(() -> EvenOddProblem.main(new String[0])));

        List<String> expected = IntStream.rangeClosed(1, 10)
                .mapToObj(i -> (i % 2 == 1 ? "OddPrinter" : "EvenPrinter") + " -> " + i)
                .collect(java.util.stream.Collectors.toList());
        expected.add("main finished");
        assertEquals(expected, lines);
    }

    @Test
    void repeatedRunsAreStable() {
        for (int i = 0; i < 20; i++) {
            List<String> lines = assertTimeoutPreemptively(TIMEOUT,
                    () -> Console.captureLines(() -> Concurrency.main(new String[0])));
            assertEquals(10, lines.size());
        }
    }
}

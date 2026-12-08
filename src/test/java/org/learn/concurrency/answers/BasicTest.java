package org.learn.concurrency.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.learn.testutil.Console;

class BasicTest {

    @Test
    void concurrentHashMapGetsIncrementedValue() throws Exception {
        List<String> lines = Console.captureLines(() -> Basic.main(new String[0]));
        assertEquals(List.of("{A=2}"), lines);
    }
}

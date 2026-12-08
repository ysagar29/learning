package org.learn.strings.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.learn.testutil.Console;

class StringTestTest {

    @Test
    void stringPoolAndInternBehaviour() throws Exception {
        List<String> lines = Console.captureLines(() -> StringTest.main(new String[0]));
        assertEquals(
                List.of("true", "false", "true", "true", "false", "true", "false", "true"),
                lines);
    }
}

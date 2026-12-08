package org.learn.collections.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.learn.testutil.Console;

class MutableKeyTest {

    @Test
    void mutatingKeyAfterInsertLeavesEntryStuck() throws Exception {
        List<String> lines = Console.captureLines(() -> MutableKeyInHashMap.main(new String[0]));
        // size, get(mutated key), get(equal-to-original key), size after remove
        assertEquals(List.of("1", "null", "null", "1"), lines);
    }

    @Test
    void equalsHashCodeContractAndMutation() throws Exception {
        List<String> lines = Console.captureLines(() -> MutableKeyPutAndGet.main(new String[0]));
        // hash equal, equals, size, get(e2), get(mutated e1), size
        assertEquals(List.of("true", "true", "1", "20", "null", "1"), lines);
    }
}

package org.learn.testutil;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

/** Captures System.out while running a block, so demo classes with a main() can be asserted on. */
public final class Console {

    @FunctionalInterface
    public interface Block {
        void run() throws Exception;
    }

    private Console() {
    }

    public static List<String> captureLines(Block block) throws Exception {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true));
        try {
            block.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString().lines().toList();
    }
}

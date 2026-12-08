package org.learn.strings.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.function.BiFunction;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class MessageFilteringTest {

    static Stream<BiFunction<String, String, String>> implementations() {
        return Stream.of(MessageFiltering::filteredMsg, MessageFilteringStringBuilder::filteredMsg);
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void sampleCase(BiFunction<String, String, String> filter) {
        assertEquals("hi ### ### yash", filter.apply(" Hello Ji, Hi I am  Yash Ji", "hi who is yash"));
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void comparisonIsCaseInsensitiveButKeepsOriginalCasing(BiFunction<String, String, String> filter) {
        assertEquals("HELLO World", filter.apply("hello WORLD", "HELLO World"));
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void unknownWordsAreReplaced(BiFunction<String, String, String> filter) {
        assertEquals("### ###", filter.apply("a b", "x y"));
    }

    @ParameterizedTest
    @MethodSource("implementations")
    void multipleSpacesInMessageAreCollapsed(BiFunction<String, String, String> filter) {
        assertEquals("a b", filter.apply("a b", "a    b"));
    }
}

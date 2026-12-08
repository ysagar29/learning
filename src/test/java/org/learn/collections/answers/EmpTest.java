package org.learn.collections.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class EmpTest {

    @Test
    void equalEmployeesHaveEqualHashCodes() {
        Emp a = new Emp(1, "A");
        Emp b = new Emp(1, "A");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void differentFieldsAreNotEqual() {
        assertNotEquals(new Emp(1, "A"), new Emp(2, "A"));
        assertNotEquals(new Emp(1, "A"), new Emp(1, "B"));
        assertNotEquals(new Emp(1, "A"), null);
    }
}

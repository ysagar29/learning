package org.stream.revision;

import java.math.BigDecimal;

/**
 * The single reusable domain record for the Stream revision exercises.
 * Fields irrelevant to a particular scenario use their neutral factory value.
 */
public record StreamItem(
        String id,
        String name,
        String department,
        int salary,
        BigDecimal amount,
        Status status,
        Gender gender
) {
    public enum Status {
        SUCCESS,
        FAILED
    }

    public enum Gender {
        MALE,
        FEMALE
    }

    public static StreamItem employee(String name, String department, int salary) {
        return new StreamItem(null, name, department, salary, BigDecimal.ZERO, null, null);
    }

    public static StreamItem student(String name, String department, Gender gender) {
        return new StreamItem(null, name, department, 0, BigDecimal.ZERO, null, gender);
    }

    public static StreamItem transaction(String id, String accountId, BigDecimal amount, Status status) {
        return new StreamItem(id, null, accountId, 0, amount, status, null);
    }
}

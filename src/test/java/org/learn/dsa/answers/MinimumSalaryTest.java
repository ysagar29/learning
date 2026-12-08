package org.learn.dsa.answers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;
import org.junit.jupiter.api.Test;

class MinimumSalaryTest {

    @Test
    void monthIndexIsZeroBasedFromStartYear() {
        assertEquals(0, MinimumSalary.getMonthIndex("01-1900"));
        assertEquals(2, MinimumSalary.getMonthIndex("03-1900"));
        assertEquals(12, MinimumSalary.getMonthIndex("01-1901"));
    }

    @Test
    void sampleCase() {
        String[] a = {"03-1900", "04-1900", "05-1900"};
        String[] b = {"03-1900", "05-1900", "05-1900"};
        int[] c = {20, 10, 15};
        assertEquals(20, MinimumSalary.findMinimumSalary(a, b, c));
        assertEquals(20, MinimumSalaryBruteForce.findMinimumSalary(a, b, c));
    }

    @Test
    void singleExpenseNeedsItsMonthlyCost() {
        String[] a = {"03-2021"};
        String[] b = {"05-2021"};
        int[] c = {10};
        assertEquals(10, MinimumSalary.findMinimumSalary(a, b, c));
    }

    @Test
    void carriedForwardMoneyIsAveraged() {
        // Month 1 costs 10, month 2 costs 30 (10 + 20): cumulative 40 over 2 months -> income 20.
        String[] a = {"01-2000", "02-2000"};
        String[] b = {"02-2000", "02-2000"};
        int[] c = {10, 20};
        assertEquals(20, MinimumSalary.findMinimumSalary(a, b, c));
    }

    @Test
    void roundsUpWhenAverageIsFractional() {
        String[] a = {"01-2000"};
        String[] b = {"03-2000"};
        int[] c = {1};
        // months: 1,1,1 -> max ceil(cumulative / months) = 1
        assertEquals(1, MinimumSalary.findMinimumSalary(a, b, c));

        String[] a2 = {"01-2000", "03-2000"};
        String[] b2 = {"01-2000", "03-2000"};
        int[] c2 = {1, 1};
        // month1: 1, month2: 0, month3: 1 -> cumulative 1,1,2 over 1,2,3 months -> ceil = 1,1,1
        assertEquals(1, MinimumSalary.findMinimumSalary(a2, b2, c2));
    }

    @Test
    void optimisedMatchesBruteForceOnRandomInput() {
        Random random = new Random(42);
        for (int round = 0; round < 200; round++) {
            int n = 1 + random.nextInt(6);
            String[] a = new String[n];
            String[] b = new String[n];
            int[] c = new int[n];
            for (int i = 0; i < n; i++) {
                int start = random.nextInt(36);
                int end = start + random.nextInt(12);
                a[i] = format(start);
                b[i] = format(end);
                c[i] = 1 + random.nextInt(100);
            }
            assertEquals(
                    MinimumSalaryBruteForce.findMinimumSalary(a, b, c),
                    MinimumSalary.findMinimumSalary(a, b, c));
        }
    }

    private static String format(int monthOffset) {
        int year = 2000 + monthOffset / 12;
        int month = monthOffset % 12 + 1;
        return String.format("%02d-%d", month, year);
    }
}

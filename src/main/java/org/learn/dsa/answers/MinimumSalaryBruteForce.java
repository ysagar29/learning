package org.learn.dsa.answers;

import static org.learn.dsa.answers.MinimumSalary.TOTAL_MONTHS;

/** Brute-force version of {@link MinimumSalary}: fills every month of every expense, O(n * months). */
public class MinimumSalaryBruteForce {

    static long findMinimumSalary(String[] A, String[] B, int[] C) {
        long[] expenses = new long[TOTAL_MONTHS];
        int n = A.length;
        int firstMonth = TOTAL_MONTHS;
        int lastMonth = -1;
        for (int i = 0; i < n; i++) {
            int startMonthIndex = MinimumSalary.getMonthIndex(A[i]);
            int endMonthIndex = MinimumSalary.getMonthIndex(B[i]);
            firstMonth = Math.min(startMonthIndex, firstMonth);
            lastMonth = Math.max(endMonthIndex, lastMonth);
            for (int j = startMonthIndex; j <= endMonthIndex; j++) {
                expenses[j] += C[i];
            }
        }

        long totalExpenses = 0;
        int monthPassed = 0;
        long result = 0;
        for (int j = firstMonth; j <= lastMonth; j++) {
            totalExpenses += expenses[j];
            monthPassed++;
            long requiredIncome = (totalExpenses + monthPassed - 1) / monthPassed;
            result = Math.max(result, requiredIncome);
        }

        return result;
    }

    public static void main(String[] args) {
        String[] A = {"03-1900", "04-1900", "05-1900"};
        String[] B = {"03-1900", "05-1900", "05-1900"};
        int[] C = {20, 10, 15};
        System.out.println(findMinimumSalary(A, B, C));
    }
}

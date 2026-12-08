package org.learn.dsa;

/*
Minimum Fixed Monthly Income
### Question There are recurring expenses. For expense i:
text
A[i] = start month
B[i] = end month
C[i] = expense per month
For example:
text
A[i] = "03-2021"
B[i] = "05-2021"
C[i] = 10
means:
text
March = 10
April = 10
May   = 10
You receive the **same fixed income every month**. Unused money carries forward.
Find the minimum monthly income such that the balance never becomes negative.
*/
public class MinimumSalary {

    public static final int START_YEAR = 1900;
    public static final int END_YEAR = 2100;
    public static final int TOTAL_MONTHS = (END_YEAR - START_YEAR + 1) * 12;

    private static long findMinimumSalary(String[] A, String[] B, int[] C) {
        long[] diff = new long[TOTAL_MONTHS];
        int n = A.length;
        int firstMonth = TOTAL_MONTHS;
        int lastMonth = -1;
        long result = 0;
        for (int i = 0; i < n; i++) {
            int startMonth = getMonthIndex(A[i]);
            int endMonth = getMonthIndex(B[i]);
            firstMonth = Math.min(firstMonth, startMonth);
            lastMonth = Math.max(lastMonth, endMonth);

            diff[startMonth] += C[i];
            diff[endMonth + 1] -= C[i];
        }

        long totalExpenses = 0;
        long monthlyExpenses = 0;
        int monthCounter = 0;

        for (int i = firstMonth; i <= lastMonth; i++) {
            monthlyExpenses += diff[i];
            totalExpenses += monthlyExpenses;
            monthCounter++;

            long requiredIncome = (totalExpenses + monthCounter - 1) / monthCounter;

            result = Math.max(result, requiredIncome);
        }

        return result;
    }

    static int getMonthIndex(String date) {
        int m = Integer.parseInt(date.substring(0, 2));
        int y = Integer.parseInt(date.substring(3));
        return ((y - START_YEAR) * 12) + m - 1; // made 0 based indexing
    }

    public static void main(String[] args) {
        String[] A = {"03-1900", "04-1900", "05-1900"};
        String[] B = {"03-1900", "05-1900", "05-1900"};
        int[] C = {20, 10, 15};
        System.out.println(findMinimumSalary(A, B, C));
    }
}

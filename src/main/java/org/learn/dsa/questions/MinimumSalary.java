package org.learn.dsa.questions;

/*
Minimum Fixed Monthly Income

There are recurring expenses. For expense i:
    A[i] = start month ("MM-YYYY")
    B[i] = end month   ("MM-YYYY", inclusive)
    C[i] = expense per month
For example A[i] = "03-2021", B[i] = "05-2021", C[i] = 10 means March = April = May = 10.

You receive the same fixed income every month. Unused money carries forward.
Find the minimum monthly income such that the balance never becomes negative.
*/
public class MinimumSalary {

    public static void main(String[] args) {
        String[] A = {"03-1900", "04-1900", "05-1900"};
        String[] B = {"03-1900", "05-1900", "05-1900"};
        int[] C = {20, 10, 15};
        System.out.println("1. Minimum salary: " + findMinimumSalary(A, B, C));
    }

    // 1. Return the minimum fixed monthly income.
    //
    // Input:    A = ["03-1900", "04-1900", "05-1900"]
    //           B = ["03-1900", "05-1900", "05-1900"]
    //           C = [20, 10, 15]
    // Monthly expenses: Mar = 20, Apr = 10, May = 25
    // Expected: 20
    public static long findMinimumSalary(String[] A, String[] B, int[] C) {
        return 0;
    }
}

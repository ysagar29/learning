package org.learn.concurrency.questions;

public class EvenOddPrinter {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("1. Print 1..10 with two threads:");
        printInOrder(10);
    }

    // 1. Start two threads, one printing the odd numbers and one the even numbers,
    //    so that 1..max are printed in order, one per line. Wait for both threads to finish.
    //    Use wait/notify or a ReentrantLock with Conditions.
    //
    // Input:    max = 10
    // Expected: 1, 2, 3, ..., 10 (each on its own line)
    public static void printInOrder(int max) throws InterruptedException {
    }
}

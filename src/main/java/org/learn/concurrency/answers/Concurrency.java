package org.learn.concurrency.answers;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Concurrency {
    public static void main(String[] args) throws InterruptedException {
        SharedResource sharedResource = new SharedResource(10);
        Thread t1 = new Thread(() -> {
            sharedResource.print(true);
        }, "OddPrinter");
        Thread t2 = new Thread(() -> {
            sharedResource.print(false);
        }, "EvenPrinter");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}

final class SharedResource {
    private int counter = 1;
    private final int MAX_COUNTER;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition evenTurn = lock.newCondition();
    private final Condition oddTurn = lock.newCondition();


    public SharedResource(int maxCounter) {
        this.MAX_COUNTER = maxCounter;
    }

    public void print(boolean isOdd) {
        while (true) {
            try {
                lock.lock();
                if (counter <= MAX_COUNTER) {
                    if (isOdd) {
                        while (counter % 2 == 0) {
                            oddTurn.await();
                        }
                    } else {
                        while (counter % 2 != 0) {
                            evenTurn.await();
                        }
                    }
                }

                if (counter > MAX_COUNTER) {
                    return;
                }

                System.out.println(counter);
                counter++;

                if (isOdd) {
                    evenTurn.signal();
                } else {
                    oddTurn.signal();
                }

            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        }
    }
}



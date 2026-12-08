package org.learn.concurrency.answers;

public class EvenOddProblem {

    public static void main(String[] args) throws InterruptedException {

        SharedClass sharedResource = new SharedClass(10);
        Thread t1 = new Thread(new OddPrinter(sharedResource), "OddPrinter");
        Thread t2 = new Thread(new EvenPrinter(sharedResource), "EvenPrinter");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("main finished");
    }
}

class EvenPrinter implements Runnable {

    private SharedClass sharedClass;

    public EvenPrinter(SharedClass sharedClass) {
        this.sharedClass = sharedClass;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (sharedClass) {
                if (sharedClass.getCounter() <= sharedClass.getMAX_COUNTER() && sharedClass.getCounter() % 2 != 0) {
                    try {
                        sharedClass.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }

                if (sharedClass.getCounter() > sharedClass.getMAX_COUNTER()) {
                    break;
                }

                sharedClass.print();
                sharedClass.notifyAll();
            }
        }
    }
}

class OddPrinter implements Runnable {
    private SharedClass sharedClass;

    public OddPrinter(SharedClass sharedClass) {
        this.sharedClass = sharedClass;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (sharedClass) {
                if (sharedClass.getCounter() <= sharedClass.getMAX_COUNTER() && sharedClass.getCounter() % 2 == 0) {
                    try {
                        sharedClass.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

                if (sharedClass.getCounter() > sharedClass.getMAX_COUNTER()) {
                    break;
                }

                sharedClass.print();
                sharedClass.notifyAll();
            }
        }
    }
}

final class SharedClass {
    private int counter = 1;
    private final int MAX_COUNTER;

    public SharedClass(int maxCounter) {
        this.MAX_COUNTER = maxCounter;
    }

    public void print() {
        System.out.printf("%s -> %d\n", Thread.currentThread().getName(), counter);
        counter++;
    }

    public int getCounter() {
        return counter;
    }

    public void setCounter(int counter) {
        this.counter = counter;
    }

    public int getMAX_COUNTER() {
        return MAX_COUNTER;
    }
}
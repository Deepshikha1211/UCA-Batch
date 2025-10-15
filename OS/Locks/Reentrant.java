package Locks;

import java.util.concurrent.locks.ReentrantLock;

public class Reentrant {

    static class Counter {
        int count; //shared variable
        ReentrantLock reentrantLock; //used to protect count so only one thread can modify it at a time.

        public Counter() {
            this.count = 0;
            this.reentrantLock = new ReentrantLock();
        }

        void increaseCount() {
            reentrantLock.lock(); // Acquire the lock
            try {
                this.count++; // Safely increment
            } finally {
                //Even if an error occurs, the lock is always released using the finally block — very important to avoid deadlocks.
                reentrantLock.unlock(); // Always release the lock
            }
        }
    }

    static class UpdateCounterUptoNThread extends Thread {
        Counter counter;
        int N;

        public UpdateCounterUptoNThread(Counter counter, int N) {
            this.counter = counter;
            this.N = N;
        }

        @Override
        public void run() {
            for (int i = 0; i < N; i++) {
                counter.increaseCount();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        //InterruptedException is handled because join() might throw it.
        int N1 = 1000000;
        int N2 = 1000000;

        Counter counter = new Counter();

        UpdateCounterUptoNThread thread1 = new UpdateCounterUptoNThread(counter, N1);
        UpdateCounterUptoNThread thread2 = new UpdateCounterUptoNThread(counter, N2);

        thread1.start();
        thread2.start();

        //Wait for both threads to finish execution before printing the result.
        thread1.join();
        thread2.join();

        System.out.println("Final Count = " + counter.count);
    }
}

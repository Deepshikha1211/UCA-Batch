package Locks;



import java.util.concurrent.Semaphore;

//A semaphore is a thread synchronization tool. We'll use a binary semaphore (new Semaphore(1)), which behaves like a lock.

public class SemaphoreLock {

    static class Counter {
        int count;
        Semaphore semaphore;

        public Counter() {
            this.count = 0;
            this.semaphore = new Semaphore(1); // Only 1 thread can access at a time
        }

        void increaseCount() {
            try {
                semaphore.acquire(); // Try to get the permit (Lock)
                this.count++;  // Critical section: safely increment shared count
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                semaphore.release(); // Always release the permit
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
        int N1 = 1000000;
        int N2 = 1000000;

        Counter counter = new Counter();

        UpdateCounterUptoNThread thread1 = new UpdateCounterUptoNThread(counter, N1);
        UpdateCounterUptoNThread thread2 = new UpdateCounterUptoNThread(counter, N2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("Final Count = " + counter.count);
    }
}


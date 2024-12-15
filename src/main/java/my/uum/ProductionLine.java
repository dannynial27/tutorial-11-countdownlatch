package my.uum;

import java.util.concurrent.CountDownLatch;

public class ProductionLine {

    public static void main(String[] args) {
        // Create a CountDownLatch with an initial count of 3 (for 3 tasks)
        CountDownLatch latch = new CountDownLatch(3);

        // Create and start three WorkerThreads
        WorkerThread worker1 = new WorkerThread("Worker-1 (Quiz)", latch);
        WorkerThread worker2 = new WorkerThread("Worker-2 (Assignment)", latch);
        WorkerThread worker3 = new WorkerThread("Worker-3 (Group Project)", latch);

        worker1.start();
        worker2.start();
        worker3.start();

        try {
            // Wait for all workers to finish their tasks
            latch.await();
            System.out.println("All tasks are completed. Final product is being assembled.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restore interrupted state
            System.out.println("Main thread was interrupted.");
        }
    }
}

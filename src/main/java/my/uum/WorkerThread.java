package my.uum;

import java.util.Random;
import java.util.concurrent.CountDownLatch;

public class WorkerThread extends Thread {
    private String workerName; // Name of the worker (e.g., Worker-1)
    private CountDownLatch latch; // Shared CountDownLatch object

    // Constructor to initialize the worker name and latch
    public WorkerThread(String workerName, CountDownLatch latch) {
        this.workerName = workerName;
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            // Simulate task completion with random sleep time (1-5 seconds)
            Random rand = new Random();
            int taskDuration = rand.nextInt(5) + 1;
            System.out.println(workerName + " is working on the task. It will take " + taskDuration + " seconds.");
            Thread.sleep(taskDuration * 1000); // Sleep for the duration of the task

            // Task completion message
            System.out.println(workerName + " has completed the task.");

            // Decrement the latch count
            latch.countDown();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // Restore interrupted state
            System.out.println(workerName + " was interrupted.");
        }
    }
}

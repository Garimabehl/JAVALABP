
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class MyTask implements Runnable {

    private int taskId;

    MyTask(int taskId) {
        this.taskId = taskId;
    }

    public void run() {

        System.out.println("Task " + taskId
                + " is executed by "
                + Thread.currentThread().getName());

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println("Task " + taskId + " interrupted!");
            Thread.currentThread().interrupt();
        }

        System.out.println("Task " + taskId + " completed!");
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating a fixed thread pool of 3 threads
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        System.out.println("Thread Pool Started");

        // Submitting five tasks
        for (int i = 1; i <= 5; i++) {
            executor.submit(new MyTask(i));
        }

        // Shutting down the executor
        executor.shutdown();

        System.out.println("Shutdown initiated...");

        try {
            // Waiting for all tasks to complete
            if (executor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("All tasks completed successfully!");
            } else {
                System.out.println("Some tasks did not finish in time.");
                executor.shutdownNow();
            }

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted!");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Executor Service Terminated");
    }
}


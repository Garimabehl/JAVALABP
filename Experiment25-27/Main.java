
import java.util.concurrent.*;

class FactorialTask implements Callable<Integer> {

    public Integer call() {
        int fact = 1;

        for (int i = 1; i <= 5; i++) {
            fact = fact * i;
        }

        return fact;
    }
}

class SquareTask implements Callable<Integer> {

    public Integer call() {
        int number = 6;
        return number * number;
    }
}

class SumTask implements Callable<Integer> {

    public Integer call() {
        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            sum = sum + i;
        }

        return sum;
    }
}

public class Main {

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {
            // Submit Callable tasks
            Future<Integer> factorial =
                    executor.submit(new FactorialTask());

            Future<Integer> square =
                    executor.submit(new SquareTask());

            Future<Integer> sum =
                    executor.submit(new SumTask());

            // Get results using Future.get()
            System.out.println("Factorial of 5: "
                    + factorial.get());

            System.out.println("Square of 6: "
                    + square.get());

            System.out.println("Sum of 1 to 10: "
                    + sum.get());

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted!");
            Thread.currentThread().interrupt();

        } catch (ExecutionException e) {
            System.out.println("Task execution failed!");
        } finally {
            executor.shutdown();
        }

        // Scheduled Executor Service
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        System.out.println("\nScheduling a task...");

        scheduler.schedule(() -> {
            System.out.println("Scheduled Task Executed After 3 Seconds!");
            scheduler.shutdown();
        }, 3, TimeUnit.SECONDS);

        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("Program Completed!");
    }
}


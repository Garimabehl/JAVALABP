
class ThreadOne extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Thread One: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread One Interrupted!");
        }
    }
}

class ThreadTwo extends Thread {

    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Thread Two: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread Two Interrupted!");
        }
    }
}

class ThreadThree extends Thread {

    public void run() {
        try {
            System.out.println("Thread Three is sleeping...");
            Thread.sleep(5000);
            System.out.println("Thread Three completed sleeping!");
        } catch (InterruptedException e) {
            System.out.println("Thread Three was interrupted!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        ThreadOne t1 = new ThreadOne();
        ThreadTwo t2 = new ThreadTwo();
        ThreadThree t3 = new ThreadThree();

        System.out.println("Starting Threads...");

        // Starting all three threads
        t1.start();
        t2.start();
        t3.start();

        try {
            // Using join()
            System.out.println("Waiting for Thread One to finish...");
            t1.join();

            System.out.println("Thread One finished!");

            t2.join();
            System.out.println("Thread Two finished!");

            // Interrupting Thread Three
            t3.interrupt();

            t3.join();

        } catch (InterruptedException e) {
            System.out.println("Main Thread Interrupted!");
        }

        System.out.println("All Threads Completed!");
    }
}

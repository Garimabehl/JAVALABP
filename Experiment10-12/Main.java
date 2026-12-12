
class MyThread extends Thread {

    public void run() {
        try {
            System.out.println("Worker Thread Started");

            System.out.println("Thread is going to sleep...");
            Thread.sleep(3000);

            System.out.println("Worker Thread Completed");

        } catch (InterruptedException e) {
            System.out.println("Thread Interrupted!");
        }
    }
}

class DaemonTask extends Thread {

    public void run() {
        while (true) {
            System.out.println("Daemon Thread is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        MyThread t1 = new MyThread();

        // NEW state
        System.out.println("State after creation: " + t1.getState());

        // Start thread
        t1.start();

        // RUNNABLE state (may be RUNNABLE or TIMED_WAITING)
        Thread.sleep(100);
        System.out.println("State after starting: " + t1.getState());

        // TIMED_WAITING state
        Thread.sleep(200);
        System.out.println("State during sleep: " + t1.getState());

        // WAITING state using join
        MyThread t2 = new MyThread();
        t2.start();

        t2.join();
        System.out.println("State after join: " + t2.getState());

        // Wait for first thread to finish
        t1.join();

        // TERMINATED state
        System.out.println("State after completion: " + t1.getState());

        // Creating Daemon Thread
        DaemonTask daemon = new DaemonTask();

        daemon.setDaemon(true);

        // Setting thread priorities
        t1.setPriority(Thread.MAX_PRIORITY);
        daemon.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Worker Priority: " + t1.getPriority());
        System.out.println("Daemon Priority: " + daemon.getPriority());

        System.out.println("Is Daemon Thread: " + daemon.isDaemon());

        daemon.start();

        Thread.sleep(2000);

        System.out.println("Main Thread Completed");
    }
}


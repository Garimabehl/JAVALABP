
class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread Class: "
                    + Thread.currentThread().getName()
                    + " - " + i);
        }
    }
}

class MyRunnable implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Interface: "
                    + Thread.currentThread().getName()
                    + " - " + i);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        // Creating thread using Thread class
        MyThread t1 = new MyThread();

        // Creating thread using Runnable interface
        MyRunnable task = new MyRunnable();
        Thread t2 = new Thread(task);

        // Starting both threads
        t1.start();
        t2.start();

        System.out.println("Main thread: "
                + Thread.currentThread().getName());
    }
}


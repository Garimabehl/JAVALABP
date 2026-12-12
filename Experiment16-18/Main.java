
class SharedResource {

    // Two independent operations
    void operationOne() {
        System.out.println(Thread.currentThread().getName()
                + " performing Operation One");

        synchronized (this) {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " Operation One: " + i);
            }
        }

        System.out.println(Thread.currentThread().getName()
                + " Operation One Completed");
    }

    void operationTwo() {
        System.out.println(Thread.currentThread().getName()
                + " performing Operation Two");

        synchronized (this) {
            for (int i = 1; i <= 3; i++) {
                System.out.println(Thread.currentThread().getName()
                        + " Operation Two: " + i);
            }
        }

        System.out.println(Thread.currentThread().getName()
                + " Operation Two Completed");
    }

    // Synchronized method solution
    synchronized void synchronizedMethod() {
        System.out.println(Thread.currentThread().getName()
                + " entered synchronized method");

        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName()
                    + " Method Task: " + i);
        }

        System.out.println(Thread.currentThread().getName()
                + " exited synchronized method");
    }
}

class MyThread extends Thread {

    SharedResource resource;
    int choice;

    MyThread(SharedResource resource, int choice, String name) {
        super(name);
        this.resource = resource;
        this.choice = choice;
    }

    public void run() {

        if (choice == 1) {
            resource.operationOne();
        } else if (choice == 2) {
            resource.operationTwo();
        } else {
            resource.synchronizedMethod();
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        SharedResource obj = new SharedResource();

        System.out.println("=== SYNCHRONIZED BLOCK ===");

        MyThread t1 = new MyThread(obj, 1, "Thread-1");
        MyThread t2 = new MyThread(obj, 2, "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\n=== SYNCHRONIZED METHOD ===");

        MyThread t3 = new MyThread(obj, 3, "Thread-3");
        MyThread t4 = new MyThread(obj, 3, "Thread-4");

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("\nAll Tasks Completed!");
    }
}


class Counter {

    int count = 0;

    // Without synchronization
    void increment() {
        count++;
    }

    // With synchronization
    synchronized void synchronizedIncrement() {
        count++;
    }
}

class MyThread extends Thread {

    Counter counter;
    boolean useSynchronization;

    MyThread(Counter counter, boolean useSynchronization) {
        this.counter = counter;
        this.useSynchronization = useSynchronization;
    }

    public void run() {

        for (int i = 1; i <= 1000; i++) {

            if (useSynchronization) {
                counter.synchronizedIncrement();
            } else {
                counter.increment();
            }
        }
    }
}

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Counter counter1 = new Counter();

        // Without Synchronization
        MyThread t1 = new MyThread(counter1, false);
        MyThread t2 = new MyThread(counter1, false);
        MyThread t3 = new MyThread(counter1, false);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("Without Synchronization:");
        System.out.println("Expected Count: 3000");
        System.out.println("Actual Count: " + counter1.count);

        // With Synchronization
        Counter counter2 = new Counter();

        MyThread t4 = new MyThread(counter2, true);
        MyThread t5 = new MyThread(counter2, true);
        MyThread t6 = new MyThread(counter2, true);

        t4.start();
        t5.start();
        t6.start();

        t4.join();
        t5.join();
        t6.join();

        System.out.println("\nWith Synchronization:");
        System.out.println("Expected Count: 3000");
        System.out.println("Actual Count: " + counter2.count);
    }
}

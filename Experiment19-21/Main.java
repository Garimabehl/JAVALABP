
import java.util.LinkedList;
import java.util.Queue;

class Buffer {

    private Queue<Integer> buffer = new LinkedList<>();
    private final int capacity = 3;

    // Producer method
    synchronized void produce(int item) throws InterruptedException {

        while (buffer.size() == capacity) {
            System.out.println("Buffer is FULL! Producer waiting...");
            wait();
        }

        buffer.add(item);

        System.out.println("Produced: " + item);
        System.out.println("Buffer Status: " + buffer);

        notifyAll();
    }

    // Consumer method
    synchronized void consume() throws InterruptedException {

        while (buffer.isEmpty()) {
            System.out.println("Buffer is EMPTY! Consumer waiting...");
            wait();
        }

        int item = buffer.remove();

        System.out.println("Consumed: " + item);
        System.out.println("Buffer Status: " + buffer);

        notifyAll();
    }
}

// Producer Thread
class Producer extends Thread {

    Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {

        try {
            for (int i = 1; i <= 6; i++) {
                buffer.produce(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println("Producer Interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}

// Consumer Thread
class Consumer extends Thread {

    Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {

        try {
            for (int i = 1; i <= 6; i++) {
                buffer.consume();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer Interrupted!");
            Thread.currentThread().interrupt();
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.setName("Producer Thread");
        consumer.setName("Consumer Thread");

        System.out.println("Producer-Consumer Problem Started");

        producer.start();
        consumer.start();

        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            System.out.println("Main Thread Interrupted!");
            Thread.currentThread().interrupt();
        }

        System.out.println("Producer-Consumer Problem Completed");
    }
}


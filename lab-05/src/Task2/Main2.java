package Task2;

import java.util.ArrayList;
import java.util.List;

public class Main2 {
    private static final int RUN_DURATION_MS = 30000;

    public static void main(String[] args) throws InterruptedException {
        System.out.println("==========STARTING==========\n");

        PrioritySharedBuffer buffer = new PrioritySharedBuffer();

        List<Producer> producers = new ArrayList<>();
        for (int i = 1; i <= 2; i++) {
            producers.add(new Producer(buffer));
        }

        List<Consumer> consumers = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            consumers.add(new Consumer(buffer));
        }

        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < producers.size(); i++) {
            Thread t = new Thread(producers.get(i), "Producer-" + (i + 1));
            threads.add(t);
            t.start();
        }
        for (int i = 0; i < consumers.size(); i++) {
            Thread t = new Thread(consumers.get(i), "Consumer-" + (i + 1));
            threads.add(t);
            t.start();
        }

        Thread.sleep(RUN_DURATION_MS);

        producers.forEach(Producer::stop);
        consumers.forEach(Consumer::stop);
        
        threads.forEach(Thread::interrupt);

        for (Thread t : threads) {
            t.join(5000);
        }

        displayResult(producers, consumers);
    }

    private static void displayResult(List<Producer> producers, List<Consumer> consumers) {
        int totalProduced = 0;
        int totalConsumed = 0;
        
        System.out.println("\n\n==========Result==========");
        System.out.println("\nProducers:");
        for (int i = 0; i < producers.size(); i++) {
            int produced = producers.get(i).getItemsProduced();
            System.out.printf("Producer-%d: %d items\n", (i + 1), produced);
            totalProduced += produced;
        }
        
        System.out.println("\nConsumers:");
        for (int j = 0; j < consumers.size(); j++) {
            int consumed = consumers.get(j).getItemsConsumed();
            System.out.printf("Consumer-%d: %d items\n", (j + 1), consumed);
            totalConsumed += consumed;
        }
        
        System.out.println("\n--------------------------------------------");
        System.out.printf("Total Items Produced: %d\n", totalProduced);
        System.out.printf("Total Items Consumed: %d\n", totalConsumed);
        System.out.println("============================================\n");
    }
}
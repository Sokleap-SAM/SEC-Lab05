package Task2;

import java.util.Random;

class Producer implements Runnable {
    private PrioritySharedBuffer buffer;
    private Random random = new Random();
    private volatile boolean running = true;
    private int itemsProduced = 0;

    public Producer(PrioritySharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (running) {
            int item = random.nextInt(100) + 1;
            try {
                buffer.produce(item);
                itemsProduced++;

                Thread.sleep(random.nextInt(901) + 100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void stop() {
        this.running = false;
    }

    public int getItemsProduced() {
        return itemsProduced;
    }
}
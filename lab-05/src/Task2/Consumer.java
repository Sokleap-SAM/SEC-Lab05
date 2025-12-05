package Task2;

import java.util.Random;

class Consumer implements Runnable {
    private PrioritySharedBuffer buffer;
    private Random random = new Random();
    private volatile boolean running = true;
    private int itemsConsumed = 0;

    public Consumer(PrioritySharedBuffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (running) {
            try {
                buffer.consume(); 
                itemsConsumed++;

                Thread.sleep(random.nextInt(101) + 900);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    public void stop() {
        this.running = false;
    }

    public int getItemsConsumed() {
        return itemsConsumed;
    }
}
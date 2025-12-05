package Task2;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.stream.Collectors;

class PrioritySharedBuffer {
    private Queue<Integer> buffer = new PriorityQueue<>(Collections.reverseOrder());
    private final int CAPACITY = 10;

    public synchronized void produce(int item) throws InterruptedException {
        while (buffer.size() == CAPACITY) {
            System.out.println(Thread.currentThread().getName() + " waiting because buffer is full");
            wait();
        }

        buffer.offer(item);
        logBufferState(item);
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (buffer.isEmpty()) {
            wait();
        }

        int item = buffer.poll();
        logBufferState(item);
        notifyAll();
        return item;
    }

    private void logBufferState(int item) {
        String threadName = Thread.currentThread().getName();
        String currentBuffer = buffer.stream()
            .sorted() 
            .map(Object::toString)
            .collect(Collectors.joining(", "));
            
        System.out.printf(
            "[%s]: %3d | Size: %2d/10 | Buffers: [%s]\n",
            threadName, item, buffer.size(), currentBuffer
        );
    }
}
package processing;

import task.ComputationTask;
import utils.ResourceBasedThreadCalculator;

import java.util.stream.IntStream;

public class Demo1_SumTaskProcessing {
    private static final int TOTAL_TASKS = 50;
    private static final int STORAGE_THRESHOLD = 50;
    private static final int QUEUE_CAPACITY = 50;

    public static void main(String[] args) throws InterruptedException {
        int threads = ResourceBasedThreadCalculator.smart(TOTAL_TASKS);
        long startTime = System.nanoTime();

        TaskQueue queue = new TaskQueue(QUEUE_CAPACITY);
        ResultStorage storage = new ResultStorage();

        IntStream.rangeClosed(1, TOTAL_TASKS).forEach(i -> {
            try {
                queue.put(new ComputationTask(i, i));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Interrupted while adding tasks to queue");
            }
        });

        System.out.println("Starting " + threads + " worker threads at " + (startTime / 1_000_000) + " ms");

        Thread[] workers = new Thread[threads];
        for (int i = 0; i < threads; i++) {
            workers[i] = new Thread(new TaskProcessor(queue, storage), "Worker-" + i);
            workers[i].start();
        }

        while (storage.size() < STORAGE_THRESHOLD) {
            Thread.sleep(100);
        }

        for (Thread t : workers) {
            t.interrupt();
        }

        for (Thread t : workers) {
            t.join();
        }

        storage.printResult();

        long endTime = System.nanoTime();
        double durationMs = (endTime - startTime) / 1_000_000.0;
        System.out.printf("Demo finished in %.3f ms%n", durationMs);
    }
}

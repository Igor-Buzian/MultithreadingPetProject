package processing;

import task.Task;

public class TaskProcessor implements Runnable{
    private final TaskQueue taskQueue;
    private final ResultStorage resultStorage;

    public TaskProcessor(TaskQueue taskQueue, ResultStorage resultStorage) {
        this.taskQueue = taskQueue;
        this.resultStorage = resultStorage;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Task task = taskQueue.take();
                log("Processing task: " + task.getDescription());

                Object result = task.execute();

                resultStorage.store(task.getId(), result);

                log("Stored result for task " + task.getId());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("Interrupted");
        }
    }

    private void log(String msg) {
        System.out.printf("[TaskProcessor-%s] %s%n",
                Thread.currentThread().getName(), msg);
    }
}

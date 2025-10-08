package task;

import java.util.concurrent.TimeUnit;

public class SimpleTask implements Task{
    private int id;
    private String description;

    public SimpleTask(int id, String description) {
        this.id = id;
        this.description = description;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public Object execute() {
        try {
            System.out.printf("[SimpleTask] Executing task %d: %s on thread %s%n",
                    id, description, Thread.currentThread().getName());

            TimeUnit.MILLISECONDS.sleep(500);
            return "Result of task " + id;

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Task " + id + " interrupted.";
        }
    }
}

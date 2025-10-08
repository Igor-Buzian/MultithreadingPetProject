package task;

public interface Task {
    int getId();
    String getDescription();
    Object execute();
}

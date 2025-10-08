package processing;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ResultStorage {
    private Map<Integer, Object> results = new ConcurrentHashMap<>();

    public void store(int taskId, Object object) {
        this.results.put(taskId, object);
    }

    public Object get(int taskId) {
        return results.get(taskId);
    }

    public void printResult() {
        System.out.println("=== Results ===");
        results.forEach(
                (id, object) ->
                        System.out.printf("TaskId: %d %n Object:%s%n", id, object));
    }

    public int size() {
        return results.size();
    }
}

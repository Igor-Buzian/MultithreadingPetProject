package task;

public class Main {
    public static void main(String[] args) {
        var t1 = new SimpleTask(1, "Print message");
        var t2 = new ComputationTask(2, 10);

        System.out.println(t1.execute());
        System.out.println(t2.execute());
    }
}

package task;

public class ComputationTask implements Task {
    private final int id;
    private final int number;

    public ComputationTask(int id, int number) {
        this.id = id;
        this.number = number;
    }

    @Override
    public Object execute() {
        long result = functional(number);
        System.out.printf("[ComputationTask] Task %d: factorial(%d) = %d on thread %s%n",
                id, number, result, Thread.currentThread().getName());
        return result;
    }

    private long functional(int number) {
        long res =1;
        for (int i=2;i<=number;i+=2){
            res *=i;
           // System.out.println("res "+i+": "+res);
        }
        return res;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getDescription() {
        return "Compute factorial of " + number;
    }
}

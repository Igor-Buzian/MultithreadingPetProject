package utils;

public class ResourceBasedThreadCalculator {
    private static final int convertByBytes = 1024;
    private static final int minValue = 1;

    public static int basedOnCPUCores() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static int basedOnMemoryMB(int perThreadMB) {
        long freeMemory = Runtime.getRuntime().freeMemory();
        return Math.max(minValue, (int) (freeMemory / (perThreadMB * convertByBytes * convertByBytes)));
    }

    public static int smart(int perThreadMB){
        int basedOnCPUCores = basedOnCPUCores();
        int basedOnMemoryMB = basedOnMemoryMB(perThreadMB);
        return Math.min(basedOnCPUCores, basedOnMemoryMB);
    }
}

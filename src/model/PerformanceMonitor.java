package model;

public class PerformanceMonitor {

    // Method to log the current memory usage
    public void logMemoryUsage() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024); // Convert bytes to megabytes
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        System.out.println("Used Memory: " + usedMemory + " MB");
        System.out.println("Free Memory: " + (totalMemory - usedMemory) + " MB");
        System.out.println("Total Memory: " + totalMemory + " MB");
        System.out.println("Max Memory: " + maxMemory + " MB");
    }

    // Method to log CPU usage - this requires more complex implementation or external libraries in Java
    public void logCpuUsage() {
        // CPU usage monitoring often requires JMX beans or OS-specific methods
        // For demonstration purposes, this is a placeholder
        System.out.println("CPU usage logging currently not implemented.");
    }

    // General performance report that could be extended to include more metrics
    public void logPerformanceReport() {
        logMemoryUsage();
        logCpuUsage(); // Note: this method needs proper implementation for real usage
    }
}

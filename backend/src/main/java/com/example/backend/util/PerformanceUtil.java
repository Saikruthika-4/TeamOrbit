package com.example.backend.util;

public final class PerformanceUtil {

    private PerformanceUtil() {
    }

    public static double calculatePerformance(int tasksCompleted, int totalTasks) {
        if (totalTasks <= 0) {
            return 0.0;
        }

        double percentage = ((double) tasksCompleted / totalTasks) * 100.0;
        return Math.max(0.0, Math.min(percentage, 100.0));
    }
}

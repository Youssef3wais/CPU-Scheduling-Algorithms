package model;

public record ProcessMetrics(
        int processId,
        int completionTime,
        int turnaroundTime,
        int waitingTime
) {}

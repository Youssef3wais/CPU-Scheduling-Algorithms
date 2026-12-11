package model;

import java.util.List;

public record SchedulingResult(
        List<GanttChartEntry> ganttChart,
        List<ProcessMetrics> processMetrics,
        double averageTurnaroundTime,
        double averageWaitingTime
) {
    public SchedulingResult {
        ganttChart = List.copyOf(ganttChart);
        processMetrics = List.copyOf(processMetrics);
    }
}

package service;

import java.util.ArrayList;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;
import model.ProcessMetrics;
import model.SchedulingResult;

public class SchedulingMetrics {

    public static SchedulingResult calculate(List<CpuProcess> processes, List<GanttChartEntry> ganttChart) {

        List<ProcessMetrics> processMetrics = new ArrayList<>();

        double totalTurnaroundTime = 0;
        double totalWaitingTime = 0;

        for (CpuProcess process : processes) {

            int completionTime = -1;

            for (GanttChartEntry entry : ganttChart) {

                if (entry.getProcessId() == process.getProcessId()) {
                    completionTime = entry.getEndTime();
                }
            }

            if (completionTime == -1) {
                throw new IllegalArgumentException(
                        "Process was not executed: " + process.getProcessId());
            }

            int turnaroundTime = completionTime - process.getArrivalTime();

            int waitingTime = turnaroundTime - process.getBurstTime();

            if (waitingTime < 0) {
                throw new IllegalArgumentException(
                        "Invalid scheduling result for process: " + process.getProcessId());
            }

            processMetrics.add(new ProcessMetrics(
                    process.getProcessId(),
                    completionTime,
                    turnaroundTime,
                    waitingTime
            ));

            totalTurnaroundTime += turnaroundTime;
            totalWaitingTime += waitingTime;
        }

        int numberOfProcesses = processes.size();

        double averageTurnaroundTime = numberOfProcesses == 0 ? 0 : totalTurnaroundTime / numberOfProcesses;

        double averageWaitingTime = numberOfProcesses == 0 ? 0 : totalWaitingTime / numberOfProcesses;

        return new SchedulingResult(
                ganttChart,
                processMetrics,
                averageTurnaroundTime,
                averageWaitingTime
        );
    }
}

package ui;

import model.GanttChartEntry;
import model.ProcessMetrics;
import model.SchedulingResult;

public class OutputHandler {

    public void displayResult(SchedulingResult result) {
        displayResult(result, "FCFS");
    }

    public void displayResult(SchedulingResult result, String algorithmName) {

        System.out.println("\n========== " + algorithmName + " Scheduling Results ==========\n");

        displayGanttChart(result);

        displayProcessMetrics(result);

        System.out.println("\nAverage Turnaround Time: "
                + String.format("%.2f", result.averageTurnaroundTime()));

        System.out.println("Average Waiting Time: "
                + String.format("%.2f", result.averageWaitingTime()));

        System.out.println("\n=============================================");
    }

    private void displayGanttChart(SchedulingResult result) {

        System.out.println("Gantt Chart:");

        for (GanttChartEntry entry : result.ganttChart()) {

            String processName = entry.isIdle() ? "IDLE" : "P" + entry.getProcessId();

            System.out.printf(
                    "| %-6s ",
                    processName
            );
        }

        System.out.println("|");

        if (!result.ganttChart().isEmpty()) {

            System.out.print(result.ganttChart().get(0).getStartTime());

            for (GanttChartEntry entry : result.ganttChart()) {

                System.out.printf(
                        "       %d",
                        entry.getEndTime()
                );
            }

            System.out.println();
        }
    }

    private void displayProcessMetrics(SchedulingResult result) {

        System.out.println("\nProcess Metrics:");

        System.out.printf(
                "%-12s %-18s %-18s %-15s%n",
                "Process ID",
                "Completion Time",
                "Turnaround Time",
                "Waiting Time"
        );

        for (ProcessMetrics metrics : result.processMetrics()) {

            System.out.printf(
                    "%-12d %-18d %-18d %-15d%n",
                    metrics.processId(),
                    metrics.completionTime(),
                    metrics.turnaroundTime(),
                    metrics.waitingTime()
            );
        }
    }
}


package algorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;
import model.SchedulingResult;
import service.SchedulingMetrics;

public class FCFS implements Scheduler {

    @Override
    public SchedulingResult schedule(List<CpuProcess> processes) {
        //setup
        if (processes == null || processes.isEmpty()) {
            throw new IllegalArgumentException(
                    "Process list cannot be null or empty");
        }

        List<CpuProcess> sortedProcesses = new ArrayList<>(processes);

        sortedProcesses.sort(
                Comparator.comparingInt(CpuProcess::getArrivalTime)
        );

        List<GanttChartEntry> ganttChart = new ArrayList<>();
        int currentTime = 0;

        //run
        for (CpuProcess process : sortedProcesses) {

            int arrivalTime = process.getArrivalTime();
            int burstTime = process.getBurstTime();
            int processId = process.getProcessId();

            // Handle CPU idle time
            if (currentTime < arrivalTime) {

                ganttChart.add(
                    new GanttChartEntry(
                        GanttChartEntry.IDLE_PROCESS_ID,
                        currentTime,
                        arrivalTime
                ));

                currentTime = arrivalTime;
            }

            // Execute the process
            int startTime = currentTime;
            int endTime = startTime + burstTime;

            ganttChart.add(new GanttChartEntry(
                    processId,
                    startTime,
                    endTime
            ));

            currentTime = endTime;
        }

        return SchedulingMetrics.calculate(processes, ganttChart);
    }
}

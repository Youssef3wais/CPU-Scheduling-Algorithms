package algorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;
import model.SchedulingResult;
import service.SchedulingMetrics;

public class SJF implements  Scheduler{
    @Override
    public SchedulingResult schedule(List<CpuProcess> processes) {
        if (processes == null || processes.isEmpty()) {
            throw new IllegalArgumentException("Process list cannot be null or empty!");
        }

        List<CpuProcess> remainingProcesses = new ArrayList<>(processes);

        remainingProcesses.sort(Comparator.comparingInt(CpuProcess::getArrivalTime));

        List<GanttChartEntry> ganttChart = new ArrayList<>();
        int currentTime = 0;

        //Process of running processes
        while (!remainingProcesses.isEmpty()) {

            CpuProcess shortestProcess = null;

            // finds shortest available process
            for (CpuProcess process : remainingProcesses) {
                if (process.getArrivalTime() <= currentTime) {
                    if (shortestProcess == null || process.getBurstTime() < shortestProcess.getBurstTime()) {
                        shortestProcess = process;
                    }         
                }       
            }

            if (shortestProcess == null) {
                int nextArrival = Integer.MAX_VALUE;

                for (CpuProcess process : remainingProcesses) {
                    nextArrival = Math.min(nextArrival, process.getArrivalTime());
                }

                ganttChart.add(new GanttChartEntry(GanttChartEntry.IDLE_PROCESS_ID, currentTime, nextArrival));

                currentTime = nextArrival;
                continue;
            }


            // Execute process
            int startTime = currentTime;
            int endTime = startTime + shortestProcess.getBurstTime();

            ganttChart.add(new GanttChartEntry(shortestProcess.getProcessId(), startTime, endTime));

            currentTime = endTime;

            remainingProcesses.remove(shortestProcess);
        }

        return SchedulingMetrics.calculate(processes, ganttChart);
    }
}

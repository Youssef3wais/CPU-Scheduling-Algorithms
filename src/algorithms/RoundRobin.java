package algorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import model.CpuProcess;
import model.GanttChartEntry;
import model.SchedulingResult;
import service.SchedulingMetrics;

public class RoundRobin implements Scheduler{
    private final int timeQuantum;

    public RoundRobin(int timeQuantum) {
        if (timeQuantum <= 0) {
            throw new IllegalArgumentException("Time Quantum must be positive");
        }

        this.timeQuantum = timeQuantum;
    }

    @Override
    public SchedulingResult schedule(List<CpuProcess> processes) {
        if (processes == null || processes.isEmpty()) {
            throw new UnsupportedOperationException("Process list cannot be null or empty!");
        }

        List<CpuProcess> sortedProcesses = new ArrayList<>(processes); 
        sortedProcesses.sort(Comparator.comparingInt(CpuProcess::getArrivalTime));

        Queue<CpuProcess> readyQueue = new LinkedList<>();

        List<GanttChartEntry> ganttChart = new ArrayList<>();

        int n = sortedProcesses.size();
        int[] remainingBurstTime = new int[n];

        for (int i = 0; i < n; i++) {
            remainingBurstTime[i] = sortedProcesses.get(i).getBurstTime();
        }

        int currentTime = 0;
        int nextProcessIndex = 0;

        while (nextProcessIndex < n || !readyQueue.isEmpty()) {

            while (nextProcessIndex < n && sortedProcesses.get(nextProcessIndex).getArrivalTime() <= currentTime) {
                readyQueue.offer(sortedProcesses.get(nextProcessIndex));

                nextProcessIndex++;
            }

            if (readyQueue.isEmpty()) {
                int nextArrival = sortedProcesses.get(nextProcessIndex).getArrivalTime();

                ganttChart.add(new GanttChartEntry(GanttChartEntry.IDLE_PROCESS_ID, currentTime, nextArrival));

                currentTime = nextArrival;

                continue;
            }

            CpuProcess currentProcess = readyQueue.poll();

            int index = sortedProcesses.indexOf(currentProcess);

            int processId = currentProcess.getProcessId();

            int executionTime = Math.min(timeQuantum, remainingBurstTime[index]);

            int startTime = currentTime;

            int endTime = currentTime + executionTime;

            ganttChart.add(new GanttChartEntry(processId, startTime, endTime));

            currentTime = endTime;

            remainingBurstTime[index] -= executionTime;

            while (nextProcessIndex < sortedProcesses.size() && sortedProcesses.get(nextProcessIndex).getArrivalTime() <= currentTime) {
                readyQueue.offer(sortedProcesses.get(nextProcessIndex));

                nextProcessIndex++;
            }

            if (remainingBurstTime[index] > 0) {
                readyQueue.offer(currentProcess);
            }
        }
        return SchedulingMetrics.calculate(processes, ganttChart);
    }
}

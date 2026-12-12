package algorithms;

import java.util.ArrayList;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;
import model.SchedulingResult;
import service.SchedulingMetrics;

public class PreemptivePriority implements Scheduler {

    @Override
    public SchedulingResult schedule(List<CpuProcess> processes) {

        List<GanttChartEntry> ganttChart = new ArrayList<>();

        int n = processes.size();

        int[] remaining = new int[n];
        boolean[] completed = new boolean[n];

        for (int i = 0; i < n; i++) {
            remaining[i] = processes.get(i).getBurstTime();
        }

        int currentTime = 0;
        int count = 0;

        while (count < n) {

            int selected = -1;

            for (int i = 0; i < n; i++) {

                if (!completed[i] &&
                    remaining[i] > 0 &&
                    processes.get(i).getArrivalTime() <= currentTime) {

                    if (selected == -1 ||
                        processes.get(i).getPriority() <
                        processes.get(selected).getPriority()) {

                        selected = i;
                    }
                }
            }

            if (selected == -1) {

                currentTime++;

            } else {

                CpuProcess p = processes.get(selected);

                ganttChart.add(new GanttChartEntry(
                    p.getProcessId(),
                    currentTime,
                    currentTime + 1
                ));

                remaining[selected]--;
                currentTime++;

                if (remaining[selected] == 0) {
                    completed[selected] = true;
                    count++;
                }
            }
        }

        return SchedulingMetrics.calculate(processes, ganttChart);
    }
}
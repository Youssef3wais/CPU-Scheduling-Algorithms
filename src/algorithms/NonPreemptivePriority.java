package algorithms;

import java.util.ArrayList;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;
import model.SchedulingResult;
import service.SchedulingMetrics;

public class NonPreemptivePriority implements Scheduler {

    @Override
    public SchedulingResult schedule(List<CpuProcess> processes) {

        List<GanttChartEntry> ganttChart = new ArrayList<>();
        boolean[] completed = new boolean[processes.size()];

        int currentTime = 0;
        int count = 0;

        while (count < processes.size()) {
            int selected = -1;

            for (int i = 0; i < processes.size(); i++) {
                if (!completed[i] && processes.get(i).getArrivalTime() <= currentTime) {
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

                int start = currentTime;
                int end = currentTime + p.getBurstTime();

                ganttChart.add(new GanttChartEntry(
                    p.getProcessId(), start, end
                ));

                currentTime = end;
                completed[selected] = true;
                count++;
            }
        }

        return SchedulingMetrics.calculate(processes, ganttChart);
    }
}
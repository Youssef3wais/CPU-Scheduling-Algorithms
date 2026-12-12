package algorithms;

import java.util.ArrayList;
import java.util.List;

import model.CpuProcess;
import model.GanttChartEntry;

public class SRTF {

    private int[] completion;

    public List<GanttChartEntry> schedule(List<CpuProcess> processes) {
        int n = processes.size();
        int[] remaining = new int[n];
        completion = new int[n];

        for (int i = 0; i < n; i++) {
            remaining[i] = processes.get(i).getBurstTime();
        }

        List<GanttChartEntry> gantt = new ArrayList<>();
        int time = 0, done = 0, running = -1, segStart = 0;

        while (done < n) {
            int best = -1;
            for (int i = 0; i < n; i++) {
                if (processes.get(i).getArrivalTime() > time || remaining[i] == 0) continue;

                if (best == -1 || remaining[i] < remaining[best]) {
                    best = i;
                } else if (remaining[i] == remaining[best]) {
                    if (i == running) {
                        best = i;
                    } else if (best != running
                            && processes.get(i).getArrivalTime() < processes.get(best).getArrivalTime()) {
                        best = i;
                    }
                }
            }

            if (best == -1) {
                if (running != -1) {
                    gantt.add(new GanttChartEntry(processes.get(running).getProcessId(), segStart, time));
                    running = -1;
                }
                time++;
                continue;
            }

            if (best != running) {
                if (running != -1) {
                    gantt.add(new GanttChartEntry(processes.get(running).getProcessId(), segStart, time));
                }
                running = best;
                segStart = time;
            }

            remaining[best]--;
            time++;

            if (remaining[best] == 0) {
                completion[best] = time;
                done++;
                gantt.add(new GanttChartEntry(processes.get(best).getProcessId(), segStart, time));
                running = -1;
            }
        }
        return gantt;
    }

    public int getCompletionTime(int index) {
        return completion[index];
    }

    public int getTurnaroundTime(CpuProcess p, int index) {
        return completion[index] - p.getArrivalTime();
    }

    public int getWaitingTime(CpuProcess p, int index) {
        return getTurnaroundTime(p, index) - p.getBurstTime();
    }
}
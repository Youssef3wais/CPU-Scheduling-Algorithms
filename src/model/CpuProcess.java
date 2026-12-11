
package model;

public class CpuProcess {
    private final int processId;
    private final int arrivalTime;
    private final int burstTime;
    private final int priority;

    public CpuProcess(int processId, int arrivalTime,
                      int burstTime, int priority) {

        this.processId = processId;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
    }

    public int getProcessId() {
        return processId;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getBurstTime() {
        return burstTime;
    }

    public int getPriority() {
        return priority;
    }
}

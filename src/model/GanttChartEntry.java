package model;

public class GanttChartEntry {

    public static final int IDLE_PROCESS_ID = -1;

    private final int processId;
    private final int startTime;
    private final int endTime;

    public GanttChartEntry(int processId, int startTime, int endTime) {
        if (processId < IDLE_PROCESS_ID) {
            throw new IllegalArgumentException("Invalid process ID");
        }

        if (startTime < 0 || endTime <= startTime) {
            throw new IllegalArgumentException("Invalid execution interval");
        }

        this.processId = processId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getProcessId() {
        return processId;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }

    public boolean isIdle() {
        return processId == IDLE_PROCESS_ID;
    }
}

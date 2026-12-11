package algorithms;

import java.util.List;
import model.CpuProcess;
import model.SchedulingResult;

public interface Scheduler {
    SchedulingResult schedule(List<CpuProcess> processes);

}

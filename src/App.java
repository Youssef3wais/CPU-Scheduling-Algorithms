import java.util.List;
import java.util.Scanner;

import algorithms.FCFS;
import algorithms.Scheduler;
import model.CpuProcess;
import model.SchedulingResult;
import ui.InputHandler;
import ui.OutputHandler;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {

            InputHandler inputHandler = new InputHandler(scanner);
            OutputHandler outputHandler = new OutputHandler();

            System.out.println("===== CPU Scheduling Simulator =====");
            System.out.println("Selected Algorithm: FCFS\n");

            List<CpuProcess> processes = inputHandler.readProcesses(false);

            Scheduler scheduler = new FCFS();

            SchedulingResult result = scheduler.schedule(processes);

            outputHandler.displayResult(result);
        }
    }
}

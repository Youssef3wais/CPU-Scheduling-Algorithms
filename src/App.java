import java.util.List;
import java.util.Scanner;

import algorithms.FCFS;
import algorithms.SJF;
import algorithms.RoundRobin;
import algorithms.NonPreemptivePriority;
import algorithms.Scheduler;
import model.CpuProcess;
import model.SchedulingResult;
import ui.InputHandler;
import ui.OutputHandler;

public class App {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            InputHandler inputHandler = new InputHandler(scanner);
            OutputHandler outputHandler = new OutputHandler();

            System.out.println("===== CPU Scheduling Simulator =====");

            while (true) {
                displayMenu();
                int choice = readMenuChoice(scanner);

                if (choice == 0) {
                    System.out.println("Exiting CPU Scheduling Simulator.");
                    return;
                }

                if (choice < 1 || choice > 6) {
                    System.out.println("Please select an option from 0 to 6.\n");
                    continue;
                }

                String algorithmName;
                Scheduler scheduler;
                boolean requiresPriority = false;

                switch (choice) {
                    case 1:
                        algorithmName = "FCFS";
                        scheduler = new FCFS();
                        break;
                    case 2:
                        algorithmName = "SJF";
                        scheduler = new SJF();
                        break;
                    case 3:
                        System.out.println("SRTF is not available yet.\n");
                        continue;
                    case 4:
                        algorithmName = "Round Robin";
                        System.out.print("Enter Time quantum: ");
                        int quantum = scanner.nextInt();
                        scheduler = new RoundRobin(quantum);
                        break;
                    case 5:
                        algorithmName = "Non-Preemptive Priority";
                        scheduler = new NonPreemptivePriority();
                        requiresPriority = true;
                        break;
                    case 6:
                        System.out.println("Preemptive Priority is not available yet.\n");
                        continue;
                    default:
                        throw new IllegalStateException("Unexpected menu choice: " + choice);
                }

                System.out.println("\nSelected Algorithm: " + algorithmName + "\n");
                List<CpuProcess> processes = inputHandler.readProcesses(requiresPriority);
                SchedulingResult result = scheduler.schedule(processes);
                outputHandler.displayResult(result, algorithmName);
            }
        }
    }

    private static void displayMenu() {
        System.out.println("Choose a scheduling algorithm:");
        System.out.println("1. First-Come, First-Served (FCFS)");
        System.out.println("2. Shortest Job First (SJF)");
        System.out.println("3. Shortest Remaining Time First (SRTF)");
        System.out.println("4. Round Robin");
        System.out.println("5. Non-Preemptive Priority");
        System.out.println("6. Preemptive Priority");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            if (!scanner.hasNext()) {
                return 0;
            }
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            scanner.next();
            System.out.print("Please enter a valid integer: ");
        }
    }
}

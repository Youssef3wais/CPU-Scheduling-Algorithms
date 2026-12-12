package ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.CpuProcess;

public class InputHandler {

    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    
        
    public List<CpuProcess> readProcesses(boolean requiresPriority) {

        int numberOfProcesses = readPositiveInt(
                "Enter number of processes: "
        );

        List<CpuProcess> processes = new ArrayList<>();

        for (int i = 0; i < numberOfProcesses; i++) {

            int processId = i + 1;

            System.out.println("\nProcess P" + processId);

            int arrivalTime = readNonNegativeInt("Arrival Time: ");

            int burstTime = readPositiveInt("Burst Time: ");

            int priority = 0;

            if (requiresPriority) {
                priority = readInt("Priority: ");
            }

            processes.add(new CpuProcess(
                    processId,
                    arrivalTime,
                    burstTime,
                    priority
            ));
        }

        return processes;
    }



    private int readInt(String message) {

        while (true) {

            System.out.print(message);
            System.out.flush();

            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }

            System.out.println("Please enter a valid integer.");
            scanner.next();
        }
    }

    public int readPositiveInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value > 0) {
                return value;
            }

            System.out.println("Value must be greater than zero.");
        }
    }

    private int readNonNegativeInt(String message) {

        while (true) {

            int value = readInt(message);

            if (value >= 0) {
                return value;
            }

            System.out.println("Value cannot be negative.");
        }
    }
}

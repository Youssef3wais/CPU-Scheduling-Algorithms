# CPU Scheduling Algorithms

A Java console application for entering CPU processes and calculating scheduling results. The application currently implements **First-Come, First-Served (FCFS)** and provides a package structure for additional scheduling algorithms.

The program accepts process arrival times and burst times, produces a Gantt chart, calculates completion, turnaround, and waiting times for every process, and prints the average turnaround and waiting times.

## Features

- Interactive console input with integer validation
- Non-negative arrival times
- Positive process burst times
- Optional priority input support in `InputHandler`
- FCFS execution using arrival time order
- CPU idle time represented in the Gantt chart
- Per-process completion, turnaround, and waiting metrics
- Average turnaround and waiting times
- Formatted console output
- Immutable scheduling result and process metric records

## Algorithms

| Algorithm | Source class | Status |
| --- | --- | --- |
| First-Come, First-Served (FCFS) | `algorithms.FCFS` | Implemented |
| Shortest Job First (SJF) | `algorithms.SJF` | Placeholder |
| Shortest Remaining Time First (SRTF) | `algorithms.SRTF` | Placeholder |
| Round Robin | `algorithms.RoundRobin` | Placeholder |
| Non-preemptive Priority | `algorithms.NonPreemptivePriority` | Placeholder |
| Preemptive Priority | `algorithms.PreemptivePriority` | Placeholder |

The placeholder classes are intentionally not yet scheduling implementations. `App.java` also uses `FCFS` directly and does not currently provide an algorithm-selection menu.

## FCFS Behavior

FCFS processes execute in ascending arrival-time order.

1. The processes are copied so the input list is not modified.
2. Processes are sorted by `arrivalTime`.
3. The scheduler starts at time `0`.
4. If the next process has not arrived, an idle interval is added to the Gantt chart.
5. The process runs continuously for its full burst time.
6. The shared metrics service calculates the result.

Processes with the same arrival time retain their original relative order because Java's `List.sort` implementation is stable for this sort operation.

## Calculated Metrics

For each process:

- **Completion Time (CT)**: The end time of its final execution interval
- **Turnaround Time (TAT)**: `Completion Time - Arrival Time`
- **Waiting Time (WT)**: `Turnaround Time - Burst Time`

The output also includes:

- **Average Turnaround Time**: Sum of turnaround times divided by process count
- **Average Waiting Time**: Sum of waiting times divided by process count

When no processes are supplied, the metrics service returns zero averages.

## Example

The console prompts for the number of processes and then asks for each process's arrival and burst time:

```text
===== CPU Scheduling Simulator =====
Selected Algorithm: FCFS

Enter number of processes: 3

Process P1
Arrival Time: 0
Burst Time: 5

Process P2
Arrival Time: 1
Burst Time: 3

Process P3
Arrival Time: 2
Burst Time: 1
```

The FCFS Gantt chart will show `P1 [0-5]`, `P2 [5-8]`, and `P3 [8-9]`. The output also prints each process's completion, turnaround, and waiting time as a table.

## Project Structure

```text
CPU Scheduling Algorithms/
|-- src/
|   |-- App.java                         # Application entry point
|   |-- algorithms/
|   |   |-- Scheduler.java               # Scheduling interface
|   |   |-- FCFS.java                    # Implemented FCFS scheduler
|   |   |-- SJF.java                     # Placeholder
|   |   |-- SRTF.java                    # Placeholder
|   |   |-- RoundRobin.java              # Placeholder
|   |   |-- NonPreemptivePriority.java   # Placeholder
|   |   `-- PreemptivePriority.java      # Placeholder
|   |-- model/
|   |   |-- CpuProcess.java              # Process ID, arrival, burst, priority
|   |   |-- GanttChartEntry.java         # Execution or idle interval
|   |   |-- ProcessMetrics.java          # Metrics for one process
|   |   `-- SchedulingResult.java        # Complete scheduler output
|   |-- service/
|   |   `-- SchedulingMetrics.java       # Shared metric calculations
|   `-- ui/
|       |-- InputHandler.java             # Interactive, validated input
|       `-- OutputHandler.java            # Gantt chart and metrics display
|-- bin/                                 # Compiled Java class files
|-- lib/                                 # External JAR dependencies
|-- .vscode/
|   `-- settings.json                    # VS Code Java source/output configuration
`-- README.md
```

The source root is `src`, compiled output is written to `bin`, and external JAR dependencies should be placed under `lib`. These locations are configured in [.vscode/settings.json](.vscode/settings.json).

## Main Classes

### `App`

Creates a `Scanner`, initializes the input and output handlers, reads the process list, invokes `FCFS.schedule(...)`, and displays the returned `SchedulingResult`.

### `Scheduler`

The `Scheduler` interface defines:

```java
SchedulingResult schedule(List<CpuProcess> processes);
```

This interface is the integration point for all algorithm implementations.

### `CpuProcess`

Stores immutable process data:

- Process ID
- Arrival time
- Burst time
- Priority

Process IDs are generated automatically as `P1`, `P2`, and so on by `InputHandler`.

### `GanttChartEntry`

Represents one execution interval with a process ID, start time, and end time. An entry is idle when its process ID is `-1`. Intervals must have a non-negative start time and a positive duration.

### `ProcessMetrics`

An immutable Java record containing a process ID, completion time, turnaround time, and waiting time.

### `SchedulingResult`

An immutable Java record containing:

- The Gantt chart entries
- Per-process metrics
- Average turnaround time
- Average waiting time

Its constructor defensively copies result lists using `List.copyOf(...)`.

### `SchedulingMetrics`

Matches process IDs to Gantt chart entries, calculates process-level metrics, validates that every process was executed and that waiting time is not negative, and creates the final `SchedulingResult`.

### `InputHandler`

Provides repeated input prompts until valid values are entered:

- Process count must be greater than zero
- Arrival time must be non-negative
- Burst time must be greater than zero
- Priority must be an integer when requested

### `OutputHandler`

Prints:

- A title identifying FCFS results
- Gantt chart process blocks and time markers
- A process metrics table
- Average turnaround and waiting times

It uses `IDLE` for intervals represented by `GanttChartEntry.IDLE_PROCESS_ID`.

## Requirements

- JDK 16 or newer

Java records are used in `SchedulingResult` and `ProcessMetrics`, so a JDK version older than 16 cannot compile the project.

Recommended:

- Visual Studio Code
- Java Extension Pack or the VS Code Java language support
- JDK 17 or newer

No third-party runtime library is currently required.

## Running the Project

### VS Code

1. Open the project folder in VS Code.
2. Install Java language support if it is not already active.
3. Open `src/App.java`.
4. Select **Run Java** or use the VS Code run/debug control.

VS Code reads [.vscode/settings.json](.vscode/settings.json) for the source path, output path, and referenced libraries.

### Command Prompt

From the project root:

```bat
javac -d bin src\App.java src\algorithms\*.java src\model\*.java src\service\*.java src\ui\*.java
java -cp bin App
```

For PowerShell, the wildcard arguments are not guaranteed to expand as source files. Use the VS Code Java runner or explicitly list the source files. A portable PowerShell command is:

```powershell
javac -d bin (Get-ChildItem -Recurse -Filter *.java -Path src).FullName
java -cp bin App
```

## Input and Output Notes

- Process IDs are assigned in input order: `P1`, `P2`, and so on.
- Priority values are collected but are not used by the current FCFS implementation.
- CPU idle gaps are included in the Gantt chart.
- FCFS ignores priority.
- FCFS is non-preemptive: each process runs for its complete burst time once scheduled.
- The current console application is fixed to FCFS and cannot switch algorithms at runtime.

## Validation and Error Handling

`InputHandler` rejects non-integer input and values outside the required range. Invalid scheduling data is also checked in the model and service layers:

- `GanttChartEntry` rejects invalid process IDs, negative start times, and intervals where the end is not later than the start.
- `SchedulingMetrics` rejects an empty executed result when a process was not found in the Gantt chart.
- `SchedulingMetrics` rejects negative waiting times.
- `FCFS` rejects a null or empty process list.

## Future Development

The next implementation work is to complete `SJF`, `SRTF`, `RoundRobin`, `NonPreemptivePriority`, and `PreemptivePriority`, then integrate them through `Scheduler`. A practical addition would be an algorithm-selection menu in `App` that chooses the scheduler and requests a time quantum or priority input where required.

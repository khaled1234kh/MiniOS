import java.util.*;

/**
 * Base class for CPU Scheduling algorithms
 */
public abstract class CPUScheduler {
    protected List<Process> processes;
    protected List<String> ganttChart;
    protected int currentTime;

    public CPUScheduler() {
        this.processes = new ArrayList<>();
        this.ganttChart = new ArrayList<>();
        this.currentTime = 0;
    }

    public void addProcess(Process p) {
        processes.add(new Process(p)); // Create a copy
    }

    public abstract void schedule();

    public void printResults() {
        System.out.println("\n=== Scheduling Results ===");
        printGanttChart();
        printTable();
        printStatistics();
    }

    protected void printGanttChart() {
        System.out.println("\nGantt Chart:");
        System.out.print("|");
        for (String entry : ganttChart) {
            System.out.print(" " + entry + " |");
        }
        System.out.println();
    }

    protected void printTable() {
        System.out.println("\nProcess Table:");
        System.out.println("| PID | Arrival | Burst | Start | Finish | Waiting | Turnaround |");
        System.out.println("|-----|---------|-------|-------|--------|---------|------------|");
        
        for (Process p : processes) {
            System.out.printf("| %3d | %7d | %5d | %5d | %6d | %7d | %10d |\n",
                p.pid, p.arrivalTime, p.burstTime, p.startTime, p.finishTime,
                p.waitingTime, p.turnaroundTime);
        }
    }

    protected void printStatistics() {
        double totalWaiting = 0;
        double totalTurnaround = 0;
        int totalBurst = 0;

        for (Process p : processes) {
            totalWaiting += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
            totalBurst += p.burstTime;
        }

        double avgWaiting = totalWaiting / processes.size();
        double avgTurnaround = totalTurnaround / processes.size();
        double cpuUtilization = (totalBurst * 100.0) / currentTime;

        System.out.println("\nStatistics:");
        System.out.printf("Average Waiting Time: %.2f\n", avgWaiting);
        System.out.printf("Average Turnaround Time: %.2f\n", avgTurnaround);
        System.out.printf("CPU Utilization: %.2f%%\n", cpuUtilization);
    }
}



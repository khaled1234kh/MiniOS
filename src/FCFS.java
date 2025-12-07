import java.util.*;

/**
 * First-Come First-Served (FCFS) Scheduling Algorithm
 */
public class FCFS extends CPUScheduler {

    @Override
    public void schedule() {
        // Sort processes by arrival time
        processes.sort((p1, p2) -> Integer.compare(p1.arrivalTime, p2.arrivalTime));

        currentTime = 0;

        for (Process p : processes) {
            // Wait if process hasn't arrived yet
            if (currentTime < p.arrivalTime) {
                currentTime = p.arrivalTime;
            }

            // Process starts
            p.startTime = currentTime;
            ganttChart.add("P" + p.pid);

            // Process executes
            currentTime += p.burstTime;

            // Process finishes
            p.finishTime = currentTime;
            p.turnaroundTime = p.finishTime - p.arrivalTime;
            p.waitingTime = p.turnaroundTime - p.burstTime;
        }
    }
}



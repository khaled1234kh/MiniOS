import java.util.*;

/**
 * Shortest Job First (SJF) - Non-Preemptive Scheduling Algorithm
 */
public class SJF extends CPUScheduler {

    @Override
    public void schedule() {
        // Sort processes by arrival time first
        processes.sort((p1, p2) -> Integer.compare(p1.arrivalTime, p2.arrivalTime));

        currentTime = 0;
        List<Process> readyQueue = new ArrayList<>();
        int processIndex = 0;

        while (processIndex < processes.size() || !readyQueue.isEmpty()) {
            // Add all processes that have arrived to ready queue
            while (processIndex < processes.size() && 
                   processes.get(processIndex).arrivalTime <= currentTime) {
                readyQueue.add(processes.get(processIndex));
                processIndex++;
            }

            if (readyQueue.isEmpty()) {
                // No process ready, advance time
                if (processIndex < processes.size()) {
                    currentTime = processes.get(processIndex).arrivalTime;
                }
                continue;
            }

            // Sort ready queue by burst time (shortest first)
            readyQueue.sort((p1, p2) -> Integer.compare(p1.burstTime, p2.burstTime));

            // Execute shortest job
            Process p = readyQueue.remove(0);
            p.startTime = currentTime;
            ganttChart.add("P" + p.pid);

            currentTime += p.burstTime;
            p.finishTime = currentTime;
            p.turnaroundTime = p.finishTime - p.arrivalTime;
            p.waitingTime = p.turnaroundTime - p.burstTime;
        }
    }
}



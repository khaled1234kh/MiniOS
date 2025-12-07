import java.util.*;

/**
 * Priority Scheduling - Non-Preemptive
 * Lower priority number = Higher priority
 */
public class PriorityScheduling extends CPUScheduler {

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

            // Sort ready queue by priority (lower number = higher priority)
            readyQueue.sort((p1, p2) -> Integer.compare(p1.priority, p2.priority));

            // Execute highest priority process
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



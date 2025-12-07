import java.util.*;

/**
 * Round Robin (RR) Scheduling Algorithm
 */
public class RoundRobin extends CPUScheduler {
    private int timeQuantum;

    public RoundRobin(int timeQuantum) {
        super();
        this.timeQuantum = timeQuantum;
    }

    @Override
    public void schedule() {
        // Sort processes by arrival time
        processes.sort((p1, p2) -> Integer.compare(p1.arrivalTime, p2.arrivalTime));

        Queue<Process> readyQueue = new LinkedList<>();
        int processIndex = 0;
        currentTime = 0;

        while (processIndex < processes.size() || !readyQueue.isEmpty()) {
            // Add all processes that have arrived
            while (processIndex < processes.size() && 
                   processes.get(processIndex).arrivalTime <= currentTime) {
                readyQueue.add(processes.get(processIndex));
                processIndex++;
            }

            if (readyQueue.isEmpty()) {
                if (processIndex < processes.size()) {
                    currentTime = processes.get(processIndex).arrivalTime;
                }
                continue;
            }

            Process p = readyQueue.poll();

            // Set start time if this is first time running
            if (p.startTime == -1) {
                p.startTime = currentTime;
            }

            ganttChart.add("P" + p.pid);

            // Execute for time quantum or remaining time, whichever is smaller
            int executionTime = Math.min(timeQuantum, p.remainingTime);
            currentTime += executionTime;
            p.remainingTime -= executionTime;

            // Add newly arrived processes during execution
            while (processIndex < processes.size() && 
                   processes.get(processIndex).arrivalTime <= currentTime) {
                readyQueue.add(processes.get(processIndex));
                processIndex++;
            }

            // If process not finished, add back to queue
            if (p.remainingTime > 0) {
                readyQueue.add(p);
            } else {
                // Process finished
                p.finishTime = currentTime;
                p.turnaroundTime = p.finishTime - p.arrivalTime;
                p.waitingTime = p.turnaroundTime - p.burstTime;
            }
        }
    }
}



/**
 * Process class to represent a process in the system
 */
public class Process {
    public int pid;              // Process ID
    public int arrivalTime;      // Arrival time
    public int burstTime;        // CPU burst time
    public int priority;         // Priority (lower number = higher priority)
    public int remainingTime;    // Remaining burst time (for preemptive algorithms)
    public int startTime;        // When process started execution
    public int finishTime;       // When process finished execution
    public int waitingTime;      // Total waiting time
    public int turnaroundTime;  // Turnaround time

    public Process(int pid, int arrivalTime, int burstTime, int priority) {
        this.pid = pid;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime;
        this.startTime = -1;
        this.finishTime = -1;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
    }

    public Process(int pid, int arrivalTime, int burstTime) {
        this(pid, arrivalTime, burstTime, 0);
    }

    // Copy constructor
    public Process(Process p) {
        this.pid = p.pid;
        this.arrivalTime = p.arrivalTime;
        this.burstTime = p.burstTime;
        this.priority = p.priority;
        this.remainingTime = p.burstTime;
        this.startTime = -1;
        this.finishTime = -1;
        this.waitingTime = 0;
        this.turnaroundTime = 0;
    }
}



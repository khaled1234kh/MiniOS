# Quick Start Guide

## How to Run the Project

1. **Open Command Prompt or Terminal**
2. **Clone or download the project, then navigate to the src folder:**
   ```bash
   git clone https://github.com/khaled1234kh/MiniOSProject.git
   cd MiniOSProject/src
   ```
   
   Or if you downloaded the ZIP file:
   ```bash
   cd MiniOSProject-main/src
   ```

3. **Compile all Java files:**
   ```bash
   javac *.java
   ```

4. **Run the program:**
   ```bash
   java MiniOS
   ```

## Example Test Cases

### Example 1: FCFS CPU Scheduling

**Input:**
- Number of processes: 3
- Process 1: PID=1, Arrival=0, Burst=5
- Process 2: PID=2, Arrival=1, Burst=3
- Process 3: PID=3, Arrival=2, Burst=8

**Expected Output:**
- Gantt Chart: | P1 | P2 | P3 |
- Process 1: Start=0, Finish=5, Waiting=0, Turnaround=5
- Process 2: Start=5, Finish=8, Waiting=4, Turnaround=7
- Process 3: Start=8, Finish=16, Waiting=6, Turnaround=14

### Example 2: Round Robin CPU Scheduling

**Input:**
- Number of processes: 3
- Time Quantum: 2
- Process 1: PID=1, Arrival=0, Burst=5
- Process 2: PID=2, Arrival=1, Burst=3
- Process 3: PID=3, Arrival=2, Burst=8

**Expected Output:**
- Gantt Chart: | P1 | P2 | P1 | P3 | P1 | P3 | P2 | P3 | P3 | P3 |
- Shows preemptive scheduling with time slices

### Example 3: Paging Memory Management

**Input:**
- Total Memory: 1000 KB
- Frame Size: 100 KB
- Number of Processes: 2
- Process 1: PID=1, Size=250 KB
- Process 2: PID=2, Size=150 KB

**Expected Output:**
- Memory Layout: Frames 0-2 allocated to P1, Frames 3-4 allocated to P2
- Page Tables showing page-to-frame mapping
- Address Translation: (Page=1, Offset=20) → Physical Address

### Example 4: Segmentation Memory Management

**Input:**
- Total Memory: 2000 KB
- Number of Processes: 1
- Process 1: PID=1
  - Segment 1: Name="Code", Size=500 KB
  - Segment 2: Name="Data", Size=300 KB

**Expected Output:**
- Segment Table: Base addresses and limits
- Address Translation: (Segment=1, Offset=50) → Physical Address

## Menu Navigation

1. **Main Menu:**
   - Option 1: CPU Scheduling
   - Option 2: Memory Management
   - Option 3: Exit

2. **CPU Scheduling Menu:**
   - Option 1: FCFS
   - Option 2: SJF
   - Option 3: Priority Scheduling
   - Option 4: Round Robin
   - Option 5: Back

3. **Memory Management Menu:**
   - Option 1: Paging
   - Option 2: Segmentation
   - Option 3: Back

## Tips

- Make sure to enter valid numbers (no negative values for times/sizes)
- For Priority Scheduling, lower number = higher priority
- For Round Robin, choose a reasonable time quantum (e.g., 2-5)
- Memory sizes should be reasonable (total memory should accommodate all processes)



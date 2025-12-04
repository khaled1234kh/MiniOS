# Mini OS Simulator - CPU Scheduling & Memory Management

A comprehensive Java-based simulator for CPU scheduling algorithms and memory management techniques, developed for **CSC311 - Operating Systems** course at Future University in Egypt.

## 📋 Project Overview

This project implements a Mini Operating System Simulator that demonstrates:

### A. CPU Scheduling Algorithms (4 implemented)
1. **First-Come First-Served (FCFS)** - Processes executed in order of arrival
2. **Shortest Job First (SJF)** - Non-preemptive, shortest job executed first
3. **Priority Scheduling** - Non-preemptive, higher priority (lower number) executed first
4. **Round Robin (RR)** - Time-sliced scheduling with configurable quantum

### B. Memory Management (2 techniques)
1. **Paging** - Non-contiguous memory allocation using fixed-size frames
2. **Segmentation** - Non-contiguous memory allocation using variable-size segments

## ✨ Features

- **CPU Scheduling Output:**
  - Gantt Chart (text-based)
  - Process Table with Start, Finish, Waiting, and Turnaround times
  - CPU Utilization percentage
  - Average Waiting Time
  - Average Turnaround Time

- **Memory Management Output:**
  - Memory layout showing frame/segment allocation
  - Page Tables (for Paging)
  - Segment Tables (for Segmentation)
  - Logical to Physical address translation

- **Two Interfaces:**
  - **Command Line Interface** (`MiniOS.java`) - Simple text-based menu
  - **Graphical User Interface** (`MiniOSGUI.java`) - User-friendly GUI with tabs (Bonus)

## 🚀 How to Run

### Prerequisites
- **Java JDK 8 or higher** (JDK 11+ recommended)
- Command line terminal or any Java IDE (NetBeans, Eclipse, IntelliJ IDEA)

### Step 1: Download/Clone the Project

```bash
git clone https://github.com/khaled1234kh/Operating-System.git
cd Operating-System/src
```

Or download the ZIP file and extract it, then navigate to the `src` folder.

### Step 2: Compile the Project

Open your terminal/command prompt in the `src` folder and run:

```bash
javac *.java
```

This will compile all Java files. You should see `.class` files created in the same directory.

**Note:** Make sure you're in the `src` directory where all `.java` files are located.

### Step 3: Run the Program

You have **two options**:

#### Option A: Command Line Interface (CLI)

```bash
java MiniOS
```

This will start the text-based menu system where you can:
- Choose CPU Scheduling algorithms
- Choose Memory Management techniques
- Enter process data interactively

#### Option B: Graphical User Interface (GUI) - Recommended

```bash
java MiniOSGUI
```

This will open a window with a tabbed interface:
- **CPU Scheduling Tab** - Add processes, select algorithm, view results
- **Paging Tab** - Configure memory, allocate processes, translate addresses
- **Segmentation Tab** - Add processes with segments, allocate memory, translate addresses

## 📖 Usage Examples

### Example 1: FCFS CPU Scheduling

**Using CLI:**
1. Run `java MiniOS`
2. Select option `1` (CPU Scheduling)
3. Select option `1` (FCFS)
4. Enter number of processes: `3`
5. Enter process details:
   - Process 1: PID=1, Arrival=0, Burst=5
   - Process 2: PID=2, Arrival=1, Burst=3
   - Process 3: PID=3, Arrival=2, Burst=8
6. View results: Gantt chart, process table, statistics

**Using GUI:**
1. Run `java MiniOSGUI`
2. Go to "CPU Scheduling" tab
3. Click "Add Process" and enter process details
4. Select "FCFS" from algorithm dropdown
5. Click "Run Scheduling"
6. View results in output area

### Example 2: Round Robin CPU Scheduling

**Input:**
- Processes: P1(Arrival=0, Burst=5), P2(Arrival=1, Burst=3), P3(Arrival=2, Burst=8)
- Time Quantum: 2

**Output:**
- Gantt Chart: | P1 | P2 | P1 | P3 | P1 | P3 | P2 | P3 | P3 | P3 |
- Shows preemptive scheduling with time slices

### Example 3: Paging Memory Management

**Input:**
- Total Memory: 1000 KB
- Frame Size: 100 KB
- Process 1: Size=250 KB (needs 3 pages)
- Process 2: Size=150 KB (needs 2 pages)

**Output:**
- Memory Layout: Frames 0-2 allocated to P1, Frames 3-4 allocated to P2
- Page Tables showing page-to-frame mapping
- Address Translation: (Page=1, Offset=20) → Physical Address

**Steps:**
1. Run `java MiniOSGUI` (or `java MiniOS` for CLI)
2. Go to "Paging" tab
3. Enter Total Memory: 1000, Frame Size: 100
4. Add Process 1: PID=1, Size=250
5. Add Process 2: PID=2, Size=150
6. Click "Allocate Memory"
7. View memory layout and page tables
8. Enter Process ID=1, Page=1, Offset=20
9. Click "Translate Address"

### Example 4: Segmentation Memory Management

**Input:**
- Total Memory: 2000 KB
- Process 1: 
  - Segment 1: Name="Code", Size=500 KB
  - Segment 2: Name="Data", Size=300 KB
- Process 2:
  - Segment 1: Name="Code", Size=400 KB
  - Segment 2: Name="Stack", Size=200 KB

**Output:**
- Segment Tables with base addresses and limits
- Address Translation: (Segment=1, Offset=50) → Physical Address

**Steps:**
1. Run `java MiniOSGUI`
2. Go to "Segmentation" tab
3. Enter Total Memory: 2000
4. Click "Add Process", enter PID=1
5. Select the process row, click "Add Segment to Selected Process"
6. Enter Name="Code", Size=500
7. Repeat for other segments
8. Click "Allocate Memory"
9. View segment tables
10. Enter Process ID=1, Segment=1, Offset=50
11. Click "Translate Address"

## 📁 Project Structure

```
Operating-System/
├── src/
│   ├── MiniOS.java              # Command-line main program
│   ├── MiniOSGUI.java           # GUI version (Bonus)
│   ├── Process.java             # Process class
│   ├── CPUScheduler.java        # Base scheduler class
│   ├── FCFS.java                # FCFS algorithm
│   ├── SJF.java                 # SJF algorithm
│   ├── PriorityScheduling.java  # Priority algorithm
│   ├── RoundRobin.java          # Round Robin algorithm
│   ├── Paging.java              # Paging memory management
│   └── Segmentation.java        # Segmentation memory management
├── README.md                    # This file
├── QUICK_START.md               # Quick start guide
└── GUI_GUIDE.md                 # GUI user guide
```

## 🔧 Troubleshooting

### Compilation Errors

**Error: `javac: command not found`**
- Make sure Java JDK is installed
- Add Java to your system PATH
- Verify installation: `java -version` and `javac -version`

**Error: `cannot find symbol`**
- Make sure you're compiling from the `src` directory
- Compile all files together: `javac *.java`

### Runtime Errors

**Error: `Could not find or load main class MiniOS`**
- Make sure you're in the `src` directory
- Verify `.class` files exist: `dir *.class` (Windows) or `ls *.class` (Linux/Mac)

**GUI doesn't open:**
- Make sure you're running `java MiniOSGUI` (not `MiniOS`)
- Check if your system supports Java Swing (usually included in JDK)

### Common Issues

**"Please add at least one process"**
- Add processes before running scheduling

**"Not enough memory"**
- Reduce process sizes or increase total memory

**"Invalid input"**
- Make sure all inputs are numbers (no letters or special characters)

## 📊 Algorithm Details

### CPU Scheduling Algorithms

1. **FCFS**: Simple queue-based, processes executed in arrival order
   - Time Complexity: O(n log n) for sorting
   - Best for: Batch systems with similar job sizes

2. **SJF**: Always selects shortest available job from ready queue
   - Time Complexity: O(n²) worst case
   - Best for: Batch systems, minimizes average waiting time

3. **Priority**: Always selects highest priority (lowest number) job
   - Time Complexity: O(n²) worst case
   - Best for: Real-time systems, priority-based systems

4. **Round Robin**: Each process gets time quantum, preempted and added back to queue
   - Time Complexity: O(n)
   - Best for: Time-sharing systems, interactive systems

### Memory Management

1. **Paging**: 
   - Divides memory into fixed-size frames
   - Divides processes into pages
   - Maps logical addresses (page, offset) to physical addresses
   - Advantages: No external fragmentation, simple allocation

2. **Segmentation**:
   - Divides memory into variable-size segments
   - Each segment has base address and limit
   - Maps logical addresses (segment, offset) to physical addresses
   - Advantages: Logical organization, protection

## 👥 Team Members

- [Add your team member names here]

## 📚 Course Information

- **Course**: CSC311 - Operating Systems
- **Instructors**: Dr Sabah Elsayed & Dr Ibrahim Desouky
- **Semester**: Fall 2025
- **TAs**: Tasnim Salah, Hadeer Khaled, Yasmina Eldafrawy, Roba Mamdouh
- **University**: Future University in Egypt

## 📝 Deliverables

- ✅ Source code (Java)
- ✅ Command-line interface
- ✅ GUI interface (Bonus)
- ✅ Documentation (README, guides)
- ✅ Multiple test cases and examples

## 🎯 Project Requirements Met

- ✅ **CPU Scheduling**: 4 algorithms implemented (FCFS, SJF, Priority, Round Robin)
- ✅ **Memory Management**: 2 techniques implemented (Paging, Segmentation)
- ✅ **Input/Output**: All required inputs and outputs implemented
- ✅ **Gantt Charts**: Text-based Gantt charts for all algorithms
- ✅ **Statistics**: CPU utilization, average waiting time, average turnaround time
- ✅ **Address Translation**: Logical to physical address translation for both paging and segmentation
- ✅ **GUI**: Optional GUI implemented (Bonus points)

## 📄 License

This project is for educational purposes only.

## 🤝 Contributing

This is a course project. For issues or questions, please contact the course TAs.

## 📞 Support

For questions or issues:
- Check the `QUICK_START.md` for quick examples
- Check the `GUI_GUIDE.md` for GUI-specific help
- Contact course TAs: Tasnim Salah, Hadeer Khaled, Yasmina Eldafrawy, Roba Mamdouh

---

**Happy Simulating! 🚀**

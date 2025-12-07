# GUI User Guide

## Running the GUI

1. **Compile all files:**
   ```bash
   cd C:\Users\MSI\Desktop\MiniOS_Simulator\src
   javac *.java
   ```

2. **Run the GUI:**
   ```bash
   java MiniOSGUI
   ```

## GUI Features

### Main Window
The GUI has **3 tabs**:
1. **CPU Scheduling** - For all CPU scheduling algorithms
2. **Paging** - For paging memory management
3. **Segmentation** - For segmentation memory management

---

## CPU Scheduling Tab

### How to Use:

1. **Add Processes:**
   - Click "Add Process" button
   - Enter Process ID, Arrival Time, Burst Time, and Priority
   - Priority can be 0 if not using Priority Scheduling
   - Processes appear in the table

2. **Remove Processes:**
   - Select a row in the table
   - Click "Remove Selected" button

3. **Select Algorithm:**
   - Choose from dropdown: FCFS, SJF, Priority, or Round Robin
   - For Round Robin, enter Time Quantum (e.g., 2)

4. **Run Scheduling:**
   - Click "Run Scheduling" button
   - Results appear in the Output area below:
     - Gantt Chart
     - Process Table with all metrics
     - Statistics (Average Waiting, Turnaround, CPU Utilization)

### Example:
- Add 3 processes:
  - P1: Arrival=0, Burst=5, Priority=0
  - P2: Arrival=1, Burst=3, Priority=0
  - P3: Arrival=2, Burst=8, Priority=0
- Select "FCFS"
- Click "Run Scheduling"
- View results in output area

---

## Paging Tab

### How to Use:

1. **Set Memory Configuration:**
   - Enter Total Memory (e.g., 1000 KB)
   - Enter Frame Size (e.g., 100 KB)

2. **Add Processes:**
   - Click "Add Process" button
   - Enter Process ID and Process Size (KB)
   - Process appears in table

3. **Allocate Memory:**
   - Click "Allocate Memory" button
   - Output shows:
     - Memory Layout (which frames are allocated)
     - Page Tables for each process

4. **Translate Address:**
   - Enter Process ID, Page Number, and Offset
   - Click "Translate Address"
   - Physical address appears in output area

### Example:
- Total Memory: 1000 KB
- Frame Size: 100 KB
- Process 1: Size=250 KB (needs 3 pages)
- Process 2: Size=150 KB (needs 2 pages)
- Click "Allocate Memory"
- View memory layout and page tables

---

## Segmentation Tab

### How to Use:

1. **Set Memory Configuration:**
   - Enter Total Memory (e.g., 2000 KB)

2. **Add Process:**
   - Click "Add Process" button
   - Enter Process ID
   - Process row appears in table

3. **Add Segments:**
   - Select the process row
   - Click "Add Segment to Selected Process"
   - Enter Segment Name and Size (KB)
   - Repeat for all segments

4. **Allocate Memory:**
   - Click "Allocate Memory" button
   - Output shows Segment Tables with base addresses and limits

5. **Translate Address:**
   - Enter Process ID, Segment Number, and Offset
   - Click "Translate Address"
   - Physical address appears in output area

### Example:
- Total Memory: 2000 KB
- Process 1:
  - Add Process (PID=1)
  - Add Segment: Name="Code", Size=500 KB
  - Add Segment: Name="Data", Size=300 KB
- Click "Allocate Memory"
- View segment tables

---

## Tips

- **CPU Scheduling:** Make sure to add at least one process before running
- **Paging:** Frame size should divide evenly into total memory
- **Segmentation:** Select a process row before adding segments
- **Address Translation:** Allocate memory first before translating addresses
- All input fields accept numbers only
- Output area is scrollable for long results

---

## Screenshots for Submission

Take screenshots of:
1. CPU Scheduling results (Gantt chart + table + statistics)
2. Paging memory layout and page tables
3. Segmentation segment tables
4. Address translation examples (both paging and segmentation)

---

## Troubleshooting

- **"Please add at least one process"**: Add processes before running
- **"Invalid input"**: Make sure all inputs are numbers
- **"Not enough memory"**: Reduce process sizes or increase total memory
- **"Process not found"**: Make sure Process ID matches an allocated process



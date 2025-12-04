import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * GUI version of Mini OS Simulator
 * Uses Java Swing for user interface
 */
public class MiniOSGUI extends JFrame {
    private JTabbedPane tabbedPane;
    
    // CPU Scheduling components
    private JTable cpuProcessTable;
    private DefaultTableModel cpuTableModel;
    private JComboBox<String> algorithmCombo;
    private JTextField quantumField;
    private JTextArea cpuOutputArea;
    private List<Process> cpuProcesses;
    
    // Paging components
    private JTextField pagingMemoryField, pagingFrameField;
    private JTable pagingProcessTable;
    private DefaultTableModel pagingTableModel;
    private JTextField pageNumField, offsetField, pidPagingField;
    private JTextArea pagingOutputArea;
    private Paging currentPaging;
    
    // Segmentation components
    private JTextField segMemoryField;
    private JTable segProcessTable;
    private DefaultTableModel segTableModel;
    private JTextField segNumField, segOffsetField, pidSegField;
    private JTextArea segOutputArea;
    private int currentSegProcessIndex = -1;
    private Segmentation currentSegmentation;

    public MiniOSGUI() {
        setTitle("Mini OS Simulator - CPU Scheduling & Memory Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        cpuProcesses = new ArrayList<>();
        
        createGUI();
    }

    private void createGUI() {
        tabbedPane = new JTabbedPane();
        
        // CPU Scheduling Tab
        tabbedPane.addTab("CPU Scheduling", createCPUSchedulingPanel());
        
        // Memory Management - Paging Tab
        tabbedPane.addTab("Paging", createPagingPanel());
        
        // Memory Management - Segmentation Tab
        tabbedPane.addTab("Segmentation", createSegmentationPanel());
        
        add(tabbedPane);
    }

    private JPanel createCPUSchedulingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top panel for input
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));
        
        // Process input section
        JPanel processInputPanel = new JPanel(new BorderLayout());
        processInputPanel.setBorder(BorderFactory.createTitledBorder("Process Input"));
        
        String[] cpuColumns = {"PID", "Arrival Time", "Burst Time", "Priority"};
        cpuTableModel = new DefaultTableModel(cpuColumns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return Integer.class;
            }
        };
        cpuProcessTable = new JTable(cpuTableModel);
        cpuProcessTable.setRowHeight(25);
        JScrollPane cpuScrollPane = new JScrollPane(cpuProcessTable);
        
        JPanel cpuButtonPanel = new JPanel(new FlowLayout());
        JButton addProcessBtn = new JButton("Add Process");
        JButton removeProcessBtn = new JButton("Remove Selected");
        
        addProcessBtn.addActionListener(e -> addCPUProcess());
        removeProcessBtn.addActionListener(e -> removeCPUProcess());
        
        cpuButtonPanel.add(addProcessBtn);
        cpuButtonPanel.add(removeProcessBtn);
        
        processInputPanel.add(cpuScrollPane, BorderLayout.CENTER);
        processInputPanel.add(cpuButtonPanel, BorderLayout.SOUTH);
        
        // Algorithm selection panel
        JPanel algoPanel = new JPanel(new FlowLayout());
        algoPanel.setBorder(BorderFactory.createTitledBorder("Algorithm Selection"));
        algoPanel.add(new JLabel("Algorithm:"));
        algorithmCombo = new JComboBox<>(new String[]{"FCFS", "SJF", "Priority", "Round Robin"});
        algoPanel.add(algorithmCombo);
        
        algoPanel.add(new JLabel("Time Quantum (for RR):"));
        quantumField = new JTextField("2", 5);
        algoPanel.add(quantumField);
        
        JButton runCPUBtn = new JButton("Run Scheduling");
        runCPUBtn.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        runCPUBtn.addActionListener(e -> runCPUScheduling());
        algoPanel.add(runCPUBtn);
        
        inputPanel.add(processInputPanel, BorderLayout.CENTER);
        inputPanel.add(algoPanel, BorderLayout.SOUTH);
        
        // Output area
        cpuOutputArea = new JTextArea();
        cpuOutputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        cpuOutputArea.setEditable(false);
        JScrollPane outputScroll = new JScrollPane(cpuOutputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(outputScroll, BorderLayout.CENTER);
        
        return panel;
    }

    private JPanel createPagingPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Top panel for memory settings
        JPanel memoryPanel = new JPanel(new FlowLayout());
        memoryPanel.setBorder(BorderFactory.createTitledBorder("Memory Configuration"));
        memoryPanel.add(new JLabel("Total Memory:"));
        pagingMemoryField = new JTextField("1000", 10);
        memoryPanel.add(pagingMemoryField);
        memoryPanel.add(new JLabel("KB"));
        
        memoryPanel.add(new JLabel("Frame Size:"));
        pagingFrameField = new JTextField("100", 10);
        memoryPanel.add(pagingFrameField);
        memoryPanel.add(new JLabel("KB"));
        
        // Process input table
        String[] pagingColumns = {"PID", "Process Size (KB)"};
        pagingTableModel = new DefaultTableModel(pagingColumns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                return Integer.class;
            }
        };
        pagingProcessTable = new JTable(pagingTableModel);
        pagingProcessTable.setRowHeight(25);
        JScrollPane pagingScrollPane = new JScrollPane(pagingProcessTable);
        
        JPanel pagingButtonPanel = new JPanel(new FlowLayout());
        JButton addPagingBtn = new JButton("Add Process");
        JButton removePagingBtn = new JButton("Remove Selected");
        JButton allocatePagingBtn = new JButton("Allocate Memory");
        
        addPagingBtn.addActionListener(e -> addPagingProcess());
        removePagingBtn.addActionListener(e -> removePagingProcess());
        allocatePagingBtn.addActionListener(e -> allocatePaging());
        
        pagingButtonPanel.add(addPagingBtn);
        pagingButtonPanel.add(removePagingBtn);
        pagingButtonPanel.add(allocatePagingBtn);
        
        // Address translation panel
        JPanel translatePanel = new JPanel(new FlowLayout());
        translatePanel.setBorder(BorderFactory.createTitledBorder("Address Translation"));
        translatePanel.add(new JLabel("Process ID:"));
        pidPagingField = new JTextField("1", 5);
        translatePanel.add(pidPagingField);
        
        translatePanel.add(new JLabel("Page Number:"));
        pageNumField = new JTextField("0", 5);
        translatePanel.add(pageNumField);
        
        translatePanel.add(new JLabel("Offset:"));
        offsetField = new JTextField("0", 5);
        translatePanel.add(offsetField);
        
        JButton translateBtn = new JButton("Translate Address");
        translateBtn.addActionListener(e -> translatePagingAddress());
        translatePanel.add(translateBtn);
        
        // Output area
        pagingOutputArea = new JTextArea();
        pagingOutputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        pagingOutputArea.setEditable(false);
        JScrollPane pagingOutputScroll = new JScrollPane(pagingOutputArea);
        pagingOutputScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        
        panel.add(memoryPanel, BorderLayout.NORTH);
        panel.add(pagingScrollPane, BorderLayout.CENTER);
        panel.add(pagingButtonPanel, BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(translatePanel, BorderLayout.NORTH);
        bottomPanel.add(pagingOutputScroll, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    private JPanel createSegmentationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Memory configuration
        JPanel memoryPanel = new JPanel(new FlowLayout());
        memoryPanel.setBorder(BorderFactory.createTitledBorder("Memory Configuration"));
        memoryPanel.add(new JLabel("Total Memory:"));
        segMemoryField = new JTextField("2000", 10);
        memoryPanel.add(segMemoryField);
        memoryPanel.add(new JLabel("KB"));
        
        // Process and segment input
        String[] segColumns = {"PID", "Segment Name", "Size (KB)"};
        segTableModel = new DefaultTableModel(segColumns, 0);
        segProcessTable = new JTable(segTableModel);
        segProcessTable.setRowHeight(25);
        JScrollPane segScrollPane = new JScrollPane(segProcessTable);
        
        JPanel segButtonPanel = new JPanel(new FlowLayout());
        JButton addSegProcessBtn = new JButton("Add Process");
        JButton addSegSegmentBtn = new JButton("Add Segment to Selected Process");
        JButton removeSegBtn = new JButton("Remove Selected");
        JButton allocateSegBtn = new JButton("Allocate Memory");
        
        addSegProcessBtn.addActionListener(e -> addSegmentationProcess());
        addSegSegmentBtn.addActionListener(e -> addSegmentationSegment());
        removeSegBtn.addActionListener(e -> removeSegmentationRow());
        allocateSegBtn.addActionListener(e -> allocateSegmentation());
        
        segButtonPanel.add(addSegProcessBtn);
        segButtonPanel.add(addSegSegmentBtn);
        segButtonPanel.add(removeSegBtn);
        segButtonPanel.add(allocateSegBtn);
        
        // Address translation
        JPanel translatePanel = new JPanel(new FlowLayout());
        translatePanel.setBorder(BorderFactory.createTitledBorder("Address Translation"));
        translatePanel.add(new JLabel("Process ID:"));
        pidSegField = new JTextField("1", 5);
        translatePanel.add(pidSegField);
        
        translatePanel.add(new JLabel("Segment Number:"));
        segNumField = new JTextField("0", 5);
        translatePanel.add(segNumField);
        
        translatePanel.add(new JLabel("Offset:"));
        segOffsetField = new JTextField("0", 5);
        translatePanel.add(segOffsetField);
        
        JButton translateSegBtn = new JButton("Translate Address");
        translateSegBtn.addActionListener(e -> translateSegmentationAddress());
        translatePanel.add(translateSegBtn);
        
        // Output area
        segOutputArea = new JTextArea();
        segOutputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        segOutputArea.setEditable(false);
        JScrollPane segOutputScroll = new JScrollPane(segOutputArea);
        segOutputScroll.setBorder(BorderFactory.createTitledBorder("Output"));
        
        panel.add(memoryPanel, BorderLayout.NORTH);
        panel.add(segScrollPane, BorderLayout.CENTER);
        panel.add(segButtonPanel, BorderLayout.SOUTH);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(translatePanel, BorderLayout.NORTH);
        bottomPanel.add(segOutputScroll, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        return panel;
    }

    // CPU Scheduling methods
    private void addCPUProcess() {
        String pidStr = JOptionPane.showInputDialog(this, "Enter Process ID:");
        if (pidStr == null) return;
        
        String arrivalStr = JOptionPane.showInputDialog(this, "Enter Arrival Time:");
        if (arrivalStr == null) return;
        
        String burstStr = JOptionPane.showInputDialog(this, "Enter Burst Time:");
        if (burstStr == null) return;
        
        String priorityStr = JOptionPane.showInputDialog(this, "Enter Priority (0 if not needed):");
        if (priorityStr == null) return;
        
        try {
            int pid = Integer.parseInt(pidStr);
            int arrival = Integer.parseInt(arrivalStr);
            int burst = Integer.parseInt(burstStr);
            int priority = Integer.parseInt(priorityStr);
            
            cpuTableModel.addRow(new Object[]{pid, arrival, burst, priority});
            cpuProcesses.add(new Process(pid, arrival, burst, priority));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers only.");
        }
    }

    private void removeCPUProcess() {
        int selectedRow = cpuProcessTable.getSelectedRow();
        if (selectedRow >= 0) {
            cpuTableModel.removeRow(selectedRow);
            cpuProcesses.remove(selectedRow);
        }
    }

    private void runCPUScheduling() {
        if (cpuProcesses.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please add at least one process!");
            return;
        }
        
        String algo = (String) algorithmCombo.getSelectedItem();
        CPUScheduler scheduler = null;
        
        if (algo.equals("FCFS")) {
            scheduler = new FCFS();
        } else if (algo.equals("SJF")) {
            scheduler = new SJF();
        } else if (algo.equals("Priority")) {
            scheduler = new PriorityScheduling();
        } else if (algo.equals("Round Robin")) {
            try {
                int quantum = Integer.parseInt(quantumField.getText());
                scheduler = new RoundRobin(quantum);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid time quantum!");
                return;
            }
        }
        
        for (Process p : cpuProcesses) {
            scheduler.addProcess(p);
        }
        
        scheduler.schedule();
        
        // Capture output
        StringBuilder output = new StringBuilder();
        output.append("=== ").append(algo).append(" Scheduling Results ===\n\n");
        
        // Gantt Chart
        output.append("Gantt Chart:\n");
        output.append("|");
        for (String entry : scheduler.ganttChart) {
            output.append(" ").append(entry).append(" |");
        }
        output.append("\n\n");
        
        // Process Table
        output.append("Process Table:\n");
        output.append("| PID | Arrival | Burst | Start | Finish | Waiting | Turnaround |\n");
        output.append("|-----|---------|-------|-------|--------|---------|------------|\n");
        
        for (Process p : scheduler.processes) {
            output.append(String.format("| %3d | %7d | %5d | %5d | %6d | %7d | %10d |\n",
                p.pid, p.arrivalTime, p.burstTime, p.startTime, p.finishTime,
                p.waitingTime, p.turnaroundTime));
        }
        
        // Statistics
        double totalWaiting = 0;
        double totalTurnaround = 0;
        int totalBurst = 0;
        
        for (Process p : scheduler.processes) {
            totalWaiting += p.waitingTime;
            totalTurnaround += p.turnaroundTime;
            totalBurst += p.burstTime;
        }
        
        double avgWaiting = totalWaiting / scheduler.processes.size();
        double avgTurnaround = totalTurnaround / scheduler.processes.size();
        double cpuUtilization = (totalBurst * 100.0) / scheduler.currentTime;
        
        output.append("\nStatistics:\n");
        output.append(String.format("Average Waiting Time: %.2f\n", avgWaiting));
        output.append(String.format("Average Turnaround Time: %.2f\n", avgTurnaround));
        output.append(String.format("CPU Utilization: %.2f%%\n", cpuUtilization));
        
        cpuOutputArea.setText(output.toString());
    }

    // Paging methods
    private void addPagingProcess() {
        String pidStr = JOptionPane.showInputDialog(this, "Enter Process ID:");
        if (pidStr == null) return;
        
        String sizeStr = JOptionPane.showInputDialog(this, "Enter Process Size (KB):");
        if (sizeStr == null) return;
        
        try {
            int pid = Integer.parseInt(pidStr);
            int size = Integer.parseInt(sizeStr);
            pagingTableModel.addRow(new Object[]{pid, size});
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers only.");
        }
    }

    private void removePagingProcess() {
        int selectedRow = pagingProcessTable.getSelectedRow();
        if (selectedRow >= 0) {
            pagingTableModel.removeRow(selectedRow);
        }
    }

    private void allocatePaging() {
        try {
            int totalMemory = Integer.parseInt(pagingMemoryField.getText());
            int frameSize = Integer.parseInt(pagingFrameField.getText());
            
            Paging paging = new Paging(totalMemory, frameSize);
            
            // Add processes
            for (int i = 0; i < pagingTableModel.getRowCount(); i++) {
                int pid = (Integer) pagingTableModel.getValueAt(i, 0);
                int size = (Integer) pagingTableModel.getValueAt(i, 1);
                paging.addProcess(pid, size);
            }
            
            if (paging.allocateMemory()) {
                StringBuilder output = new StringBuilder();
                
                // Memory Layout
                output.append("=== Memory Layout (Frames) ===\n");
                output.append("Frame | Content\n");
                output.append("------|-------------------\n");
                for (int i = 0; i < paging.numFrames; i++) {
                    output.append(String.format("%5d | %s\n", i, paging.memoryLayout[i]));
                }
                
                // Page Tables
                output.append("\n=== Page Tables ===\n");
                for (java.util.Map.Entry<Integer, java.util.List<Integer>> entry : paging.pageTables.entrySet()) {
                    int pid = entry.getKey();
                    java.util.List<Integer> frames = entry.getValue();
                    output.append("\nProcess ").append(pid).append(" Page Table:\n");
                    output.append("Page | Frame\n");
                    output.append("-----|------\n");
                    for (int page = 0; page < frames.size(); page++) {
                        output.append(String.format("%4d | %5d\n", page, frames.get(page)));
                    }
                }
                
                pagingOutputArea.setText(output.toString());
                currentPaging = paging; // Store for address translation
                JOptionPane.showMessageDialog(this, "Memory allocated successfully!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter valid numbers.");
        }
    }

    private void translatePagingAddress() {
        if (currentPaging == null) {
            JOptionPane.showMessageDialog(this, "Please allocate memory first!");
            return;
        }
        
        try {
            int pid = Integer.parseInt(pidPagingField.getText());
            int pageNum = Integer.parseInt(pageNumField.getText());
            int offset = Integer.parseInt(offsetField.getText());
            
            if (!currentPaging.pageTables.containsKey(pid)) {
                JOptionPane.showMessageDialog(this, "Process " + pid + " not found!");
                return;
            }
            
            java.util.List<Integer> frames = currentPaging.pageTables.get(pid);
            if (pageNum < 0 || pageNum >= frames.size()) {
                JOptionPane.showMessageDialog(this, "Invalid page number!");
                return;
            }
            
            int frameSize = currentPaging.getFrameSize();
            if (offset < 0 || offset >= frameSize) {
                JOptionPane.showMessageDialog(this, "Invalid offset! (Must be 0 to " + (frameSize - 1) + ")");
                return;
            }
            
            int frameNumber = frames.get(pageNum);
            int physicalAddress = (frameNumber * frameSize) + offset;
            
            StringBuilder result = new StringBuilder();
            result.append("=== Address Translation ===\n");
            result.append("Logical Address: (Page=").append(pageNum).append(", Offset=").append(offset).append(")\n");
            result.append("Frame Number: ").append(frameNumber).append("\n");
            result.append("Physical Address = (Frame ").append(frameNumber).append(" × ").append(frameSize).append(") + ").append(offset).append("\n");
            result.append("Physical Address = ").append(physicalAddress).append("\n");
            
            pagingOutputArea.append("\n" + result.toString());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers only.");
        }
    }

    // Segmentation methods
    private void addSegmentationProcess() {
        String pidStr = JOptionPane.showInputDialog(this, "Enter Process ID:");
        if (pidStr == null) return;
        
        try {
            int pid = Integer.parseInt(pidStr);
            segTableModel.addRow(new Object[]{pid, "", 0});
            currentSegProcessIndex = segTableModel.getRowCount() - 1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid Process ID!");
        }
    }

    private void addSegmentationSegment() {
        int selectedRow = segProcessTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select a process row first!");
            return;
        }
        
        String name = JOptionPane.showInputDialog(this, "Enter Segment Name:");
        if (name == null) return;
        
        String sizeStr = JOptionPane.showInputDialog(this, "Enter Segment Size (KB):");
        if (sizeStr == null) return;
        
        try {
            int size = Integer.parseInt(sizeStr);
            int pid = (Integer) segTableModel.getValueAt(selectedRow, 0);
            segTableModel.setValueAt(name, selectedRow, 1);
            segTableModel.setValueAt(size, selectedRow, 2);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid segment size!");
        }
    }

    private void removeSegmentationRow() {
        int selectedRow = segProcessTable.getSelectedRow();
        if (selectedRow >= 0) {
            segTableModel.removeRow(selectedRow);
        }
    }

    private void allocateSegmentation() {
        try {
            int totalMemory = Integer.parseInt(segMemoryField.getText());
            Segmentation segmentation = new Segmentation(totalMemory);
            
            // Group segments by process
            java.util.Map<Integer, java.util.List<Object[]>> processMap = new java.util.HashMap<>();
            for (int i = 0; i < segTableModel.getRowCount(); i++) {
                int pid = (Integer) segTableModel.getValueAt(i, 0);
                String name = (String) segTableModel.getValueAt(i, 1);
                int size = (Integer) segTableModel.getValueAt(i, 2);
                
                if (!processMap.containsKey(pid)) {
                    processMap.put(pid, new java.util.ArrayList<>());
                }
                processMap.get(pid).add(new Object[]{name, size});
            }
            
            // Add processes and segments
            for (java.util.Map.Entry<Integer, java.util.List<Object[]>> entry : processMap.entrySet()) {
                int pid = entry.getKey();
                segmentation.addProcess(pid);
                for (Object[] seg : entry.getValue()) {
                    segmentation.addSegment(pid, (String) seg[0], (Integer) seg[1]);
                }
            }
            
            if (segmentation.allocateMemory()) {
                StringBuilder output = new StringBuilder();
                
                // Segment Tables
                output.append("=== Segment Tables ===\n");
                for (java.util.Map.Entry<Integer, Segmentation.SegmentTable> entry : segmentation.segmentTables.entrySet()) {
                    int pid = entry.getKey();
                    Segmentation.SegmentTable st = entry.getValue();
                    
                    output.append("\nProcess ").append(pid).append(" Segment Table:\n");
                    output.append("Segment | Base  | Limit\n");
                    output.append("--------|-------|------\n");
                    
                    for (int i = 0; i < st.segments.size(); i++) {
                        Segmentation.Segment seg = st.segments.get(i);
                        output.append(String.format("%7d | %5d | %5d  (%s)\n", i, seg.base, seg.limit, seg.name));
                    }
                }
                
                segOutputArea.setText(output.toString());
                currentSegmentation = segmentation; // Store for address translation
                JOptionPane.showMessageDialog(this, "Memory allocated successfully!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter valid numbers.");
        }
    }

    private void translateSegmentationAddress() {
        if (currentSegmentation == null) {
            JOptionPane.showMessageDialog(this, "Please allocate memory first!");
            return;
        }
        
        try {
            int pid = Integer.parseInt(pidSegField.getText());
            int segNum = Integer.parseInt(segNumField.getText());
            int offset = Integer.parseInt(segOffsetField.getText());
            
            if (!currentSegmentation.segmentTables.containsKey(pid)) {
                JOptionPane.showMessageDialog(this, "Process " + pid + " not found!");
                return;
            }
            
            Segmentation.SegmentTable st = currentSegmentation.segmentTables.get(pid);
            if (segNum < 0 || segNum >= st.segments.size()) {
                JOptionPane.showMessageDialog(this, "Invalid segment number!");
                return;
            }
            
            Segmentation.Segment seg = st.segments.get(segNum);
            if (offset < 0 || offset >= seg.limit) {
                JOptionPane.showMessageDialog(this, "Invalid offset! (Must be 0 to " + (seg.limit - 1) + ")");
                return;
            }
            
            int physicalAddress = seg.base + offset;
            
            StringBuilder result = new StringBuilder();
            result.append("=== Address Translation ===\n");
            result.append("Logical Address: (Segment=").append(segNum).append(", Offset=").append(offset).append(")\n");
            result.append("Segment Base: ").append(seg.base).append("\n");
            result.append("Segment Limit: ").append(seg.limit).append("\n");
            result.append("Physical Address = ").append(seg.base).append(" + ").append(offset).append(" = ").append(physicalAddress).append("\n");
            
            segOutputArea.append("\n" + result.toString());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter numbers only.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new MiniOSGUI().setVisible(true);
        });
    }
}


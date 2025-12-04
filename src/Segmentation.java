import java.util.*;

/**
 * Segmentation Memory Management System
 */
public class Segmentation {
    private int totalMemory;
    public Map<Integer, SegmentTable> segmentTables; // Process ID -> Segment Table
    private List<ProcessSegment> processes;

    public static class Segment {
        String name;
        int size;
        int base;
        int limit;

        public Segment(String name, int size) {
            this.name = name;
            this.size = size;
            this.base = -1; // Not allocated yet
            this.limit = size;
        }
    }

    public static class SegmentTable {
        int pid;
        List<Segment> segments;

        public SegmentTable(int pid) {
            this.pid = pid;
            this.segments = new ArrayList<>();
        }
    }

    public static class ProcessSegment {
        int pid;
        List<Segment> segments;

        public ProcessSegment(int pid) {
            this.pid = pid;
            this.segments = new ArrayList<>();
        }
    }

    public Segmentation(int totalMemory) {
        this.totalMemory = totalMemory;
        this.segmentTables = new HashMap<>();
        this.processes = new ArrayList<>();
    }

    public void addProcess(int pid) {
        ProcessSegment ps = new ProcessSegment(pid);
        processes.add(ps);
    }

    public void addSegment(int pid, String segmentName, int segmentSize) {
        for (ProcessSegment ps : processes) {
            if (ps.pid == pid) {
                ps.segments.add(new Segment(segmentName, segmentSize));
                return;
            }
        }
    }

    public boolean allocateMemory() {
        // Calculate total memory needed
        int totalNeeded = 0;
        for (ProcessSegment ps : processes) {
            for (Segment seg : ps.segments) {
                totalNeeded += seg.size;
            }
        }

        if (totalNeeded > totalMemory) {
            System.out.println("Error: Not enough memory! Needed: " + totalNeeded + ", Available: " + totalMemory);
            return false;
        }

        // Simple contiguous allocation (first-fit)
        int currentBase = 0;

        for (ProcessSegment ps : processes) {
            SegmentTable st = new SegmentTable(ps.pid);
            
            for (Segment seg : ps.segments) {
                seg.base = currentBase;
                currentBase += seg.size;
                st.segments.add(seg);
            }
            
            segmentTables.put(ps.pid, st);
        }

        return true;
    }

    public void printSegmentTables() {
        System.out.println("\n=== Segment Tables ===");
        for (Map.Entry<Integer, SegmentTable> entry : segmentTables.entrySet()) {
            int pid = entry.getKey();
            SegmentTable st = entry.getValue();
            
            System.out.println("\nProcess " + pid + " Segment Table:");
            System.out.println("Segment | Base  | Limit");
            System.out.println("--------|-------|------");
            
            for (int i = 0; i < st.segments.size(); i++) {
                Segment seg = st.segments.get(i);
                System.out.printf("%7d | %5d | %5d  (%s)\n", i, seg.base, seg.limit, seg.name);
            }
        }
    }

    public void translateAddress(int pid, int segmentNumber, int offset) {
        if (!segmentTables.containsKey(pid)) {
            System.out.println("Error: Process " + pid + " not found!");
            return;
        }

        SegmentTable st = segmentTables.get(pid);
        if (segmentNumber < 0 || segmentNumber >= st.segments.size()) {
            System.out.println("Error: Invalid segment number!");
            return;
        }

        Segment seg = st.segments.get(segmentNumber);
        if (offset < 0 || offset >= seg.limit) {
            System.out.println("Error: Invalid offset! (Must be 0 to " + (seg.limit - 1) + ")");
            return;
        }

        int physicalAddress = seg.base + offset;

        System.out.println("\n=== Address Translation ===");
        System.out.println("Logical Address: (Segment=" + segmentNumber + ", Offset=" + offset + ")");
        System.out.println("Segment Base: " + seg.base);
        System.out.println("Segment Limit: " + seg.limit);
        System.out.println("Physical Address = " + seg.base + " + " + offset + " = " + physicalAddress);
    }
}


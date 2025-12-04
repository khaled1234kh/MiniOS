import java.util.*;

/**
 * Paging Memory Management System
 */
public class Paging {
    private int totalMemory;
    private int frameSize;
    public int numFrames;
    public Map<Integer, List<Integer>> pageTables; // Process ID -> List of frame numbers
    public String[] memoryLayout; // Frame -> Process Page info
    private List<ProcessMemory> processes;
    
    public int getFrameSize() { return frameSize; }

    public static class ProcessMemory {
        int pid;
        int size;
        int numPages;

        public ProcessMemory(int pid, int size, int frameSize) {
            this.pid = pid;
            this.size = size;
            this.numPages = (int) Math.ceil((double) size / frameSize);
        }
    }

    public Paging(int totalMemory, int frameSize) {
        this.totalMemory = totalMemory;
        this.frameSize = frameSize;
        this.numFrames = totalMemory / frameSize;
        this.pageTables = new HashMap<>();
        this.memoryLayout = new String[numFrames];
        this.processes = new ArrayList<>();
        
        // Initialize memory layout as free
        for (int i = 0; i < numFrames; i++) {
            memoryLayout[i] = "Free";
        }
    }

    public void addProcess(int pid, int processSize) {
        ProcessMemory pm = new ProcessMemory(pid, processSize, frameSize);
        processes.add(pm);
    }

    public boolean allocateMemory() {
        List<Integer> freeFrames = new ArrayList<>();
        for (int i = 0; i < numFrames; i++) {
            if (memoryLayout[i].equals("Free")) {
                freeFrames.add(i);
            }
        }

        // Check if we have enough frames
        int totalPagesNeeded = 0;
        for (ProcessMemory pm : processes) {
            totalPagesNeeded += pm.numPages;
        }

        if (freeFrames.size() < totalPagesNeeded) {
            System.out.println("Error: Not enough memory frames available!");
            return false;
        }

        // Allocate frames to processes
        int frameIndex = 0;
        for (ProcessMemory pm : processes) {
            List<Integer> frames = new ArrayList<>();
            for (int page = 0; page < pm.numPages; page++) {
                int frame = freeFrames.get(frameIndex++);
                frames.add(frame);
                memoryLayout[frame] = "P" + pm.pid + " Page " + page;
            }
            pageTables.put(pm.pid, frames);
        }

        return true;
    }

    public void printMemoryLayout() {
        System.out.println("\n=== Memory Layout (Frames) ===");
        System.out.println("Frame | Content");
        System.out.println("------|-------------------");
        for (int i = 0; i < numFrames; i++) {
            System.out.printf("%5d | %s\n", i, memoryLayout[i]);
        }
    }

    public void printPageTables() {
        System.out.println("\n=== Page Tables ===");
        for (Map.Entry<Integer, List<Integer>> entry : pageTables.entrySet()) {
            int pid = entry.getKey();
            List<Integer> frames = entry.getValue();
            System.out.println("\nProcess " + pid + " Page Table:");
            System.out.println("Page | Frame");
            System.out.println("-----|------");
            for (int page = 0; page < frames.size(); page++) {
                System.out.printf("%4d | %5d\n", page, frames.get(page));
            }
        }
    }

    public void translateAddress(int pid, int pageNumber, int offset) {
        if (!pageTables.containsKey(pid)) {
            System.out.println("Error: Process " + pid + " not found!");
            return;
        }

        List<Integer> frames = pageTables.get(pid);
        if (pageNumber < 0 || pageNumber >= frames.size()) {
            System.out.println("Error: Invalid page number!");
            return;
        }

        if (offset < 0 || offset >= frameSize) {
            System.out.println("Error: Invalid offset! (Must be 0 to " + (frameSize - 1) + ")");
            return;
        }

        int frameNumber = frames.get(pageNumber);
        int physicalAddress = (frameNumber * frameSize) + offset;

        System.out.println("\n=== Address Translation ===");
        System.out.println("Logical Address: (Page=" + pageNumber + ", Offset=" + offset + ")");
        System.out.println("Frame Number: " + frameNumber);
        System.out.println("Physical Address = (Frame " + frameNumber + " × " + frameSize + ") + " + offset);
        System.out.println("Physical Address = " + physicalAddress);
    }
}


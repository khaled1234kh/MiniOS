import java.util.*;

/**
 * Mini Operating System Simulator
 * Main menu system for CPU Scheduling and Memory Management
 */
public class MiniOS {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   Mini OS Simulator");
        System.out.println("   CPU Scheduling & Memory Management");
        System.out.println("========================================\n");

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. CPU Scheduling");
            System.out.println("2. Memory Management");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    cpuSchedulingMenu();
                    break;
                case 2:
                    memoryManagementMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using Mini OS Simulator!");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void cpuSchedulingMenu() {
        System.out.println("\n=== CPU Scheduling ===");
        System.out.println("1. First-Come First-Served (FCFS)");
        System.out.println("2. Shortest Job First (SJF)");
        System.out.println("3. Priority Scheduling");
        System.out.println("4. Round Robin (RR)");
        System.out.println("5. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();
        if (choice == 5) return;

        List<Process> processes = inputProcesses(choice == 3 || choice == 4);

        CPUScheduler scheduler = null;

        switch (choice) {
            case 1:
                scheduler = new FCFS();
                break;
            case 2:
                scheduler = new SJF();
                break;
            case 3:
                scheduler = new PriorityScheduling();
                break;
            case 4:
                System.out.print("Enter Time Quantum: ");
                int quantum = getIntInput();
                scheduler = new RoundRobin(quantum);
                break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        // Add processes to scheduler
        for (Process p : processes) {
            scheduler.addProcess(p);
        }

        // Schedule and display results
        scheduler.schedule();
        scheduler.printResults();
    }

    private static List<Process> inputProcesses(boolean needPriority) {
        List<Process> processes = new ArrayList<>();
        System.out.print("\nEnter number of processes: ");
        int numProcesses = getIntInput();

        for (int i = 0; i < numProcesses; i++) {
            System.out.println("\nProcess " + (i + 1) + ":");
            System.out.print("  Process ID: ");
            int pid = getIntInput();
            System.out.print("  Arrival Time: ");
            int arrival = getIntInput();
            System.out.print("  Burst Time: ");
            int burst = getIntInput();

            if (needPriority) {
                System.out.print("  Priority: ");
                int priority = getIntInput();
                processes.add(new Process(pid, arrival, burst, priority));
            } else {
                processes.add(new Process(pid, arrival, burst));
            }
        }

        return processes;
    }

    private static void memoryManagementMenu() {
        System.out.println("\n=== Memory Management ===");
        System.out.println("1. Paging");
        System.out.println("2. Segmentation");
        System.out.println("3. Back to Main Menu");
        System.out.print("Enter your choice: ");

        int choice = getIntInput();

        switch (choice) {
            case 1:
                pagingMenu();
                break;
            case 2:
                segmentationMenu();
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private static void pagingMenu() {
        System.out.println("\n=== Paging System ===");
        System.out.print("Enter Total Physical Memory Size: ");
        int totalMemory = getIntInput();
        System.out.print("Enter Frame Size: ");
        int frameSize = getIntInput();

        Paging paging = new Paging(totalMemory, frameSize);

        System.out.print("Enter Number of Processes: ");
        int numProcesses = getIntInput();

        for (int i = 0; i < numProcesses; i++) {
            System.out.println("\nProcess " + (i + 1) + ":");
            System.out.print("  Process ID: ");
            int pid = getIntInput();
            System.out.print("  Process Size: ");
            int size = getIntInput();
            paging.addProcess(pid, size);
        }

        // Allocate memory
        if (paging.allocateMemory()) {
            paging.printMemoryLayout();
            paging.printPageTables();

            // Address translation
            System.out.println("\n=== Address Translation ===");
            System.out.print("Enter Process ID: ");
            int pid = getIntInput();
            System.out.print("Enter Page Number: ");
            int pageNum = getIntInput();
            System.out.print("Enter Offset: ");
            int offset = getIntInput();
            paging.translateAddress(pid, pageNum, offset);
        }
    }

    private static void segmentationMenu() {
        System.out.println("\n=== Segmentation System ===");
        System.out.print("Enter Total Physical Memory Size: ");
        int totalMemory = getIntInput();

        Segmentation segmentation = new Segmentation(totalMemory);

        System.out.print("Enter Number of Processes: ");
        int numProcesses = getIntInput();

        for (int i = 0; i < numProcesses; i++) {
            System.out.println("\nProcess " + (i + 1) + ":");
            System.out.print("  Process ID: ");
            int pid = getIntInput();
            segmentation.addProcess(pid);

            System.out.print("  Number of Segments: ");
            int numSegments = getIntInput();

            for (int j = 0; j < numSegments; j++) {
                System.out.println("  Segment " + (j + 1) + ":");
                System.out.print("    Segment Name: ");
                String name = scanner.nextLine();
                System.out.print("    Segment Size: ");
                int size = getIntInput();
                segmentation.addSegment(pid, name, size);
            }
        }

        // Allocate memory
        if (segmentation.allocateMemory()) {
            segmentation.printSegmentTables();

            // Address translation
            System.out.println("\n=== Address Translation ===");
            System.out.print("Enter Process ID: ");
            int pid = getIntInput();
            System.out.print("Enter Segment Number: ");
            int segNum = getIntInput();
            System.out.print("Enter Offset: ");
            int offset = getIntInput();
            segmentation.translateAddress(pid, segNum, offset);
        }
    }

    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
}



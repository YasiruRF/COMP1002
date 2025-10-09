import java.io.*;
import java.util.*;

public class HeapMenu {
    private static Scanner scanner = new Scanner(System.in);
    private static DSAHeap heap = null;

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   Heap Implementation - Menu");
        System.out.println("===========================================\n");

        heap = new DSAHeap(100);

        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createNewHeap();
                    break;
                case 2:
                    loadCSV();
                    break;
                case 3:
                    addEntry();
                    break;
                case 4:
                    removeEntry();
                    break;
                case 5:
                    displayHeap();
                    break;
                case 6:
                    sortCurrentHeap();
                    break;
                case 7:
                    heapSortCSV();
                    break;
                case 8:
                    displayStatistics();
                    break;
                case 9:
                    exit = true;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n========== MENU ==========");
        System.out.println("1. Create New Heap");
        System.out.println("2. Load CSV File into Heap");
        System.out.println("3. Add Entry to Heap");
        System.out.println("4. Remove Entry from Heap");
        System.out.println("5. Display Heap");
        System.out.println("6. Sort Current Heap (HeapSort)");
        System.out.println("7. Load and Sort CSV File");
        System.out.println("8. Display Statistics");
        System.out.println("9. Exit");
        System.out.println("==========================");
    }

    private static void createNewHeap() {
        System.out.println("\n--- Create New Heap ---");
        System.out.println("WARNING: This will erase all current data.");
        System.out.print("Are you sure? (y/n): ");
        String confirm = scanner.nextLine().toLowerCase();

        if (confirm.equals("y")) {
            int size = getIntInput("Enter heap size: ");
            if (size > 0) {
                heap = new DSAHeap(size);
                System.out.println("New heap created with size " + size);
            } else {
                System.out.println("Invalid size. Operation cancelled.");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void loadCSV() {
        System.out.println("\n--- Load CSV File into Heap ---");
        System.out.println("1. RandomNames7000.csv");
        System.out.println("2. Custom file");

        int choice = getIntInput("Select (1-2): ");
        String filename;

        if (choice == 1) {
            filename = "RandomNames7000.csv";
        } else if (choice == 2) {
            System.out.print("Enter filename: ");
            filename = scanner.nextLine();
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        loadFromCSV(filename);
    }

    private static void loadFromCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int successCount = 0;
            int errorCount = 0;

            System.out.println("\nLoading from " + filename + "...");
            heap = new DSAHeap(10000);

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length < 2) {
                        parts = line.split("\t");
                    }

                    if (parts.length >= 2) {
                        try {
                            int id = Integer.parseInt(parts[0].trim());
                            String name = parts[1].trim();
                            heap.add(id, name);
                            successCount++;

                            if (successCount % 100 == 0) {
                                System.out.println("  Loaded " + successCount + " entries...");
                            }
                        } catch (NumberFormatException | IllegalStateException e) {
                            errorCount++;
                        }
                    } else {
                        errorCount++;
                    }
                }
            }

            System.out.println("\n=== Loading Complete ===");
            System.out.println("Successfully loaded: " + successCount);
            System.out.println("Errors: " + errorCount);
            System.out.println("Current heap count: " + heap.getCount());

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void addEntry() {
        System.out.print("\nEnter Priority (Student ID): ");
        String priorityStr = scanner.nextLine();
        System.out.print("Enter Value (Name): ");
        String value = scanner.nextLine();

        try {
            int priority = Integer.parseInt(priorityStr);
            heap.add(priority, value);
            System.out.println("Entry added. Heap count: " + heap.getCount());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid priority.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeEntry() {
        try {
            DSAHeapEntry entry = heap.remove();
            System.out.println("\nRemoved: " + entry.getPriority() + " - " + entry.getValue());
            System.out.println("Remaining: " + heap.getCount());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayHeap() {
        heap.display();
    }

    private static void sortCurrentHeap() {
        System.out.println("\n--- Sort Current Heap ---");

        if (heap.isEmpty()) {
            System.out.println("Heap is empty! Add entries first.");
            return;
        }

        // Extract all entries from heap into array
        int count = heap.getCount();
        DSAHeapEntry[] array = new DSAHeapEntry[count];

        System.out.println("Extracting " + count + " entries from heap...");

        // Create temporary copy of heap data
        DSAHeap tempHeap = new DSAHeap(count);
        for (int i = 0; i < count; i++) {
            DSAHeapEntry entry = heap.remove();
            array[i] = new DSAHeapEntry(entry.getPriority(), entry.getValue());
            tempHeap.add(entry.getPriority(), entry.getValue());
        }

        // Restore original heap
        heap = tempHeap;

        System.out.println("\nBefore sorting (first 5):");
        for (int i = 0; i < Math.min(5, array.length); i++) {
            System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
        }

        // Sort
        long start = System.currentTimeMillis();
        HeapSort.heapSort(array, array.length);
        long end = System.currentTimeMillis();

        System.out.println("\nAfter sorting (first 5):");
        for (int i = 0; i < Math.min(5, array.length); i++) {
            System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
        }

        System.out.println("\nLast 5:");
        for (int i = Math.max(0, array.length - 5); i < array.length; i++) {
            System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
        }

        // Verify
        boolean sorted = verifySorted(array);
        System.out.println("\nTime: " + (end - start) + " ms");
        System.out.println("Verification: " + (sorted ? "PASS" : "FAIL"));

        // Export option
        System.out.print("\nExport sorted data? (y/n): ");
        String export = scanner.nextLine().toLowerCase();
        if (export.equals("y")) {
            System.out.print("Filename: ");
            String filename = scanner.nextLine();
            exportData(array, filename);
        }
    }

    private static void heapSortCSV() {
        System.out.println("\n--- Load and Sort CSV File ---");
        System.out.println("1. RandomNames7000.csv");
        System.out.println("2. Custom file");

        int choice = getIntInput("Select (1-2): ");
        String filename;

        if (choice == 1) {
            filename = "RandomNames7000.csv";
        } else if (choice == 2) {
            System.out.print("Enter filename: ");
            filename = scanner.nextLine();
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        performHeapSort(filename);
    }

    private static void performHeapSort(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            ArrayList<DSAHeapEntry> list = new ArrayList<>();

            System.out.println("\nReading " + filename + "...");

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length < 2) {
                        parts = line.split("\t");
                    }

                    if (parts.length >= 2) {
                        try {
                            int id = Integer.parseInt(parts[0].trim());
                            String name = parts[1].trim();
                            list.add(new DSAHeapEntry(id, name));
                        } catch (NumberFormatException e) {
                            // Skip invalid
                        }
                    }
                }
            }

            if (list.isEmpty()) {
                System.out.println("No valid data found.");
                return;
            }

            System.out.println("Read " + list.size() + " entries");

            DSAHeapEntry[] array = list.toArray(new DSAHeapEntry[0]);

            System.out.println("\nBefore sorting (first 5):");
            for (int i = 0; i < Math.min(5, array.length); i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }

            // Sort
            System.out.println("\nSorting...");
            long start = System.currentTimeMillis();
            HeapSort.heapSort(array, array.length);
            long end = System.currentTimeMillis();

            System.out.println("\nAfter sorting (first 5):");
            for (int i = 0; i < Math.min(5, array.length); i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }

            System.out.println("\nLast 5:");
            for (int i = Math.max(0, array.length - 5); i < array.length; i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }

            // Verify
            boolean sorted = verifySorted(array);
            System.out.println("\nTime: " + (end - start) + " ms");
            System.out.println("Verification: " + (sorted ? "PASS" : "FAIL"));

            // Export
            System.out.print("\nExport sorted data? (y/n): ");
            String export = scanner.nextLine().toLowerCase();
            if (export.equals("y")) {
                System.out.print("Filename: ");
                String outFile = scanner.nextLine();
                exportData(array, outFile);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void exportData(DSAHeapEntry[] array, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (DSAHeapEntry entry : array) {
                pw.println(entry.getPriority() + "," + entry.getValue());
            }
            System.out.println("Exported " + array.length + " entries to " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting: " + e.getMessage());
        }
    }

    private static void displayStatistics() {
        System.out.println("\n=== Heap Statistics ===");
        System.out.println("Entries: " + heap.getCount());
        System.out.println("Empty: " + (heap.isEmpty() ? "Yes" : "No"));
    }

    private static boolean verifySorted(DSAHeapEntry[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i].getPriority() < array[i - 1].getPriority()) {
                return false;
            }
        }
        return true;
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }
}
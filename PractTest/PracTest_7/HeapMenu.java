import java.io.*;
import java.util.Scanner;

public class HeapMenu {
    private static Scanner scanner = new Scanner(System.in);
    private static DSAHeap heap = null;

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   Heap Implementation - Menu");
        System.out.println("===========================================\n");

        // Initialize with default size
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
                    heapSortCSV();
                    break;
                case 7:
                    displayStatistics();
                    break;
                case 8:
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
        System.out.println("2. Load CSV File");
        System.out.println("3. Add Entry");
        System.out.println("4. Remove Entry");
        System.out.println("5. Display Heap");
        System.out.println("6. HeapSort CSV File");
        System.out.println("7. Display Statistics");
        System.out.println("8. Exit");
        System.out.println("==========================");
    }

    private static void createNewHeap() {
        System.out.println("\n--- Create New Heap ---");
        System.out.println("WARNING: This will erase all current data.");
        System.out.print("Are you sure you want to continue? (y/n): ");
        String confirm = scanner.nextLine().toLowerCase();

        if (confirm.equals("y")) {
            int size = getIntInput("Enter the initial size for the new heap: ");
            if (size > 0) {
                heap = new DSAHeap(size);
                System.out.println("New heap created with size of " + size + ".");
            } else {
                System.out.println("Invalid size. Operation cancelled.");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    private static void loadCSV() {
        System.out.println("\n--- Load Data from CSV ---");
        System.out.println("1. Load from RandomNames7000.csv");
        System.out.println("2. Load from a custom file");

        int choice = getIntInput("Select file (1-2): ");
        String filename;

        switch (choice) {
            case 1:
                filename = "RandomNames7000.csv";
                break;
            case 2:
                System.out.print("Enter filename: ");
                filename = scanner.nextLine();
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        loadFromCSV(filename);
    }

    private static void loadFromCSV(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineCount = 0;
            int successCount = 0;
            int errorCount = 0;

            System.out.println("\n========================================");
            System.out.println("Loading data from " + filename + "...");
            System.out.println("========================================");

            // Create new heap with appropriate size
            heap = new DSAHeap(10000);

            while ((line = br.readLine()) != null) {
                lineCount++;
                line = line.trim();

                if (!line.isEmpty()) {
                    String[] parts = line.split("\t", 2);

                    // Handle comma-separated if tab-separated fails
                    if (parts.length < 2) {
                        parts = line.split(",", 2);
                    }

                    if (parts.length == 2) {
                        try {
                            String studentIdStr = parts[0].trim();
                            String name = parts[1].trim();

                            // Parse student ID as priority
                            int studentId = Integer.parseInt(studentIdStr);

                            heap.add(studentId, name);
                            successCount++;

                            // Print progress every 100 entries
                            if (successCount % 100 == 0) {
                                System.out.println("Progress: " + successCount + " entries loaded successfully...");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Line " + lineCount + ": ERROR - Invalid Student ID format - Skipping");
                            errorCount++;
                        } catch (IllegalStateException e) {
                            System.out.println("Line " + lineCount + ": ERROR - Heap is full - Skipping");
                            errorCount++;
                        }
                    } else {
                        System.out.println("Line " + lineCount
                                + ": ERROR - Invalid format (expected: ID,Name or ID\tName) - Skipping");
                        errorCount++;
                    }
                }
            }

            System.out.println("\n========================================");
            System.out.println("Loading Complete!");
            System.out.println("========================================");
            System.out.println("Total lines processed: " + lineCount);
            System.out.println("Successfully loaded: " + successCount + " entries");
            System.out.println("Errors: " + errorCount);
            System.out.println("Current heap count: " + heap.getCount());
            System.out.println("========================================\n");

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
            System.out.println("Please make sure the file exists in the current directory.");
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
            System.out.println("Entry added successfully.");
            System.out.println("Current heap count: " + heap.getCount());
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid priority. Must be an integer.");
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeEntry() {
        try {
            DSAHeapEntry entry = heap.remove();
            System.out.println("\nRemoved highest priority entry:");
            System.out.println("Priority (Student ID): " + entry.getPriority());
            System.out.println("Value (Name): " + entry.getValue());
            System.out.println("Remaining entries in heap: " + heap.getCount());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayHeap() {
        heap.display();
    }

    private static void heapSortCSV() {
        System.out.println("\n--- HeapSort CSV File ---");
        System.out.println("1. Sort RandomNames7000.csv");
        System.out.println("2. Sort a custom file");

        int choice = getIntInput("Select file (1-2): ");
        String filename;

        switch (choice) {
            case 1:
                filename = "RandomNames7000.csv";
                break;
            case 2:
                System.out.print("Enter filename: ");
                filename = scanner.nextLine();
                break;
            default:
                System.out.println("Invalid choice.");
                return;
        }

        performHeapSort(filename);
    }

    private static void performHeapSort(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineCount = 0;
            int successCount = 0;

            // Read all entries into a list
            java.util.ArrayList<DSAHeapEntry> list = new java.util.ArrayList<>();

            System.out.println("\n========================================");
            System.out.println("Reading data from " + filename + "...");
            System.out.println("========================================");

            while ((line = br.readLine()) != null) {
                lineCount++;
                line = line.trim();

                if (!line.isEmpty()) {
                    String[] parts = line.split("\t", 2);

                    // Handle comma-separated if tab-separated fails
                    if (parts.length < 2) {
                        parts = line.split(",", 2);
                    }

                    if (parts.length == 2) {
                        try {
                            int studentId = Integer.parseInt(parts[0].trim());
                            String name = parts[1].trim();
                            list.add(new DSAHeapEntry(studentId, name));
                            successCount++;

                            if (successCount % 100 == 0) {
                                System.out.println("Progress: " + successCount + " entries read...");
                            }
                        } catch (NumberFormatException e) {
                            // Skip invalid entries
                        }
                    }
                }
            }

            if (list.isEmpty()) {
                System.out.println("No valid data found in file.");
                return;
            }

            System.out.println("Total entries read: " + successCount);
            System.out.println("\n--- Before Sorting ---");
            System.out.println("First 5 entries:");
            for (int i = 0; i < Math.min(5, list.size()); i++) {
                DSAHeapEntry entry = list.get(i);
                System.out.println("  " + entry.getPriority() + " - " + entry.getValue());
            }

            // Convert to array and sort
            DSAHeapEntry[] array = list.toArray(new DSAHeapEntry[0]);

            System.out.println("\n========================================");
            System.out.println("Performing HeapSort on " + array.length + " entries...");
            System.out.println("========================================");

            long startTime = System.currentTimeMillis();
            HeapSort.heapSort(array, array.length);
            long endTime = System.currentTimeMillis();

            System.out.println("Sorting completed in " + (endTime - startTime) + " ms");

            System.out.println("\n--- After Sorting ---");
            System.out.println("First 5 entries:");
            for (int i = 0; i < Math.min(5, array.length); i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }

            System.out.println("\nLast 5 entries:");
            for (int i = Math.max(0, array.length - 5); i < array.length; i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }

            // Verify sorting
            boolean isSorted = true;
            for (int i = 1; i < array.length; i++) {
                if (array[i].getPriority() < array[i - 1].getPriority()) {
                    isSorted = false;
                    System.out.println("ERROR: Sort failed at index " + i);
                    break;
                }
            }

            System.out.println("\n========================================");
            System.out.println(
                    "Verification: " + (isSorted ? "PASS - Array correctly sorted!" : "FAIL - Sort error detected!"));
            System.out.println("========================================\n");

            // Ask if user wants to export
            System.out.print("Do you want to export sorted data to CSV? (y/n): ");
            String confirm = scanner.nextLine().toLowerCase();
            if (confirm.equals("y")) {
                System.out.print("Enter output filename (e.g., sorted_output.csv): ");
                String outFilename = scanner.nextLine();
                exportSortedData(array, outFilename);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
            System.out.println("Please make sure the file exists in the current directory.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void exportSortedData(DSAHeapEntry[] array, String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            int count = 0;
            for (DSAHeapEntry entry : array) {
                pw.println(entry.getPriority() + "," + entry.getValue());
                count++;
            }
            System.out.println("Successfully exported " + count + " entries to " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting file: " + e.getMessage());
        }
    }

    private static void displayStatistics() {
        System.out.println("\n========================================");
        System.out.println("           Heap Statistics");
        System.out.println("========================================");
        System.out.println("Current number of entries: " + heap.getCount());
        System.out.println("Heap is " + (heap.isEmpty() ? "empty" : "not empty"));
        System.out.println("========================================\n");
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
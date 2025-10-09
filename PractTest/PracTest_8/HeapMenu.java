import java.io.*;
import java.util.*;


public class HeapMenu {
    private static DSAHeap heap;
    private static Scanner sc;
    private static DSAHeapEntry[] sortedArray;

    public static void main(String[] args) {
        sc = new Scanner(System.in);
        heap = new DSAHeap(100);
        
        int choice;
        do {
            displayMenu();
            choice = getIntInput("Enter choice: ");
            System.out.println();
            
            switch (choice) {
                case 1:
                    addToHeap();
                    break;
                case 2:
                    removeFromHeap();
                    break;
                case 3:
                    displayHeap();
                    break;
                case 4:
                    loadCSV();
                    break;
                case 5:
                    heapSortCSV();
                    break;
                case 6:
                    displaySortedArray();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
            
        } while (choice != 0);
        
        sc.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== HEAP MENU ===");
        System.out.println("1. Add to heap");
        System.out.println("2. Remove from heap");
        System.out.println("3. Display heap");
        System.out.println("4. Read CSV file into heap");
        System.out.println("5. HeapSort CSV data");
        System.out.println("6. Display sorted data");
        System.out.println("0. Exit");
    }

    private static void addToHeap() {
        int priority = getIntInput("Enter priority: ");
        System.out.print("Enter value: ");
        String value = sc.nextLine();
        
        try {
            heap.add(priority, value);
            System.out.println("Added successfully. Count: " + heap.getCount());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeFromHeap() {
        try {
            DSAHeapEntry entry = heap.remove();
            System.out.println("Removed: " + entry);
            System.out.println("Remaining: " + heap.getCount());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayHeap() {
        heap.display();
    }

    private static void loadCSV() {
        String filename = "RandomNames7000.csv";
        System.out.println("Loading from " + filename);
        sortedArray = null; // Invalidate sorted data

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            int count = 0;
            
            // Clear heap
            heap = new DSAHeap(10000);
            
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    if (parts.length >= 2) {
                        try {
                            int id = Integer.parseInt(parts[0].trim());
                            String name = parts[1].trim();
                            heap.add(id, name);
                            count++;
                        } catch (NumberFormatException e) {
                            // Skip invalid lines
                        }
                    }
                }
            }
            br.close();
            
            System.out.println("Loaded " + count + " entries into heap");
            
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void heapSortCSV() {
        String filename = "RandomNames7000.csv";
        System.out.println("Loading from " + filename);
        sortedArray = null; // Invalidate previous sorted data

        try {
            // Read CSV into array
            ArrayList<DSAHeapEntry> list = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String line;
            
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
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
            br.close();
            
            if (list.isEmpty()) {
                System.out.println("No data loaded");
                return;
            }
            
            // Convert to array and sort
            DSAHeapEntry[] array = list.toArray(new DSAHeapEntry[0]);
            
            System.out.println("\nFirst 5 before sort:");
            for (int i = 0; i < Math.min(5, array.length); i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }
            
            long start = System.currentTimeMillis();
            HeapSort.heapSort(array, array.length);
            long end = System.currentTimeMillis();
            
            sortedArray = array; // Store the sorted array

            System.out.println("\nFirst 5 after sort:");
            for (int i = 0; i < Math.min(5, array.length); i++) {
                System.out.println("  " + array[i].getPriority() + " - " + array[i].getValue());
            }
            
            System.out.println("\nSorted " + array.length + " entries in " + (end - start) + " ms");
            
            // Verify
            boolean sorted = true;
            for (int i = 1; i < array.length; i++) {
                if (array[i].getPriority() < array[i-1].getPriority()) {
                    sorted = false;
                    break;
                }
            }
            System.out.println("Verification: " + (sorted ? "PASS" : "FAIL"));
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displaySortedArray() {
        System.out.println("--- Displaying Sorted Data ---");
        if (sortedArray == null) {
            System.out.println("No data has been sorted yet. Please run option 5 first.");
            return;
        }

        System.out.println("Total entries: " + sortedArray.length);

        System.out.println("\nFirst 10 entries (sorted ascending):");
        for (int i = 0; i < Math.min(10, sortedArray.length); i++) {
            System.out.println("  " + sortedArray[i]);
        }

        System.out.println("\nLast 10 entries (sorted ascending):");
        for (int i = Math.max(0, sortedArray.length - 10); i < sortedArray.length; i++) {
            System.out.println("  " + sortedArray[i]);
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
            }
        }
    }
}
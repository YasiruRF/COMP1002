import java.io.*;
import java.util.*;

/**
 * TestHeap - Test driver for DSAHeap and HeapSort
 * Tests basic heap operations and heap sort with file data
 */
public class TestHeap {

    public static void main(String[] args) {
        System.out.println("=== HEAP TESTING ===\n");

        // Test 1: Basic heap operations
        testBasicHeapOperations();

        // Test 2: HeapSort with small test data
        testHeapSortSmall();

        // Test 3: Load from CSV and sort
        if (args.length > 0) {
            testHeapSortFromFile(args[0]);
        } else {
            System.out.println("\nTo test with CSV file, run: java TestHeap RandomNames7000.csv");
            // Try default file name
            testHeapSortFromFile("RandomNames7000.csv");
        }
    }

    /**
     * Test basic heap add and remove operations
     */
    private static void testBasicHeapOperations() {
        System.out.println("--- Test 1: Basic Heap Operations ---");

        DSAHeap heap = new DSAHeap(20);

        // Add some test data
        System.out.println("Adding elements to heap:");
        int[] priorities = { 5, 8, 3, 10, 2, 9, 1 };
        String[] values = { "Five", "Eight", "Three", "Ten", "Two", "Nine", "One" };

        for (int i = 0; i < priorities.length; i++) {
            System.out.println("  Adding: priority=" + priorities[i] + ", value=" + values[i]);
            heap.add(priorities[i], values[i]);
        }

        heap.display();

        // Remove elements
        System.out.println("Removing elements (should come out in descending priority order):");
        while (!heap.isEmpty()) {
            DSAHeapEntry entry = heap.remove();
            System.out.println("  Removed: " + entry);
        }

        System.out.println("\n✓ Basic operations test completed\n");
    }

    /**
     * Test heap sort with small dataset
     */
    private static void testHeapSortSmall() {
        System.out.println("--- Test 2: HeapSort with Small Dataset ---");

        // Create test array matching lecture example
        int[] testPriorities = { 5, 4, 1, 11, 10, 3, 2, 16, 12 };
        DSAHeapEntry[] testArray = new DSAHeapEntry[testPriorities.length];

        System.out.println("Original array:");
        for (int i = 0; i < testPriorities.length; i++) {
            testArray[i] = new DSAHeapEntry(testPriorities[i], "Value" + testPriorities[i]);
            System.out.print(testPriorities[i] + " ");
        }
        System.out.println();

        // Sort using in-place heapSort
        HeapSort.heapSort(testArray, testArray.length);

        System.out.println("\nSorted array:");
        for (int i = 0; i < testArray.length; i++) {
            System.out.print(testArray[i].getPriority() + " ");
        }
        System.out.println();

        // Verify it's sorted
        boolean isSorted = true;
        for (int i = 1; i < testArray.length; i++) {
            if (testArray[i].getPriority() < testArray[i - 1].getPriority()) {
                isSorted = false;
                break;
            }
        }

        if (isSorted) {
            System.out.println("✓ Array is correctly sorted");
        } else {
            System.out.println("✗ Array is NOT sorted correctly");
        }
        System.out.println();
    }

    /**
     * Load data from CSV file and perform heap sort
     * 
     * @param filename Name of CSV file to load
     */
    private static void testHeapSortFromFile(String filename) {
        System.out.println("--- Test 3: HeapSort from CSV File ---");
        System.out.println("Loading file: " + filename);

        try {
            // Read the file
            ArrayList<DSAHeapEntry> dataList = loadCSV(filename);

            if (dataList.isEmpty()) {
                System.out.println("No data loaded from file.");
                return;
            }

            System.out.println("Loaded " + dataList.size() + " entries");

            // Convert to array
            DSAHeapEntry[] dataArray = dataList.toArray(new DSAHeapEntry[0]);

            // Show first few entries before sorting
            System.out.println("\nFirst 5 entries before sorting:");
            for (int i = 0; i < Math.min(5, dataArray.length); i++) {
                System.out.println("  " + dataArray[i]);
            }

            // Sort the array
            long startTime = System.currentTimeMillis();
            HeapSort.heapSort(dataArray, dataArray.length);
            long endTime = System.currentTimeMillis();

            System.out.println("\nSorting completed in " + (endTime - startTime) + " ms");

            // Show first few entries after sorting
            System.out.println("\nFirst 5 entries after sorting:");
            for (int i = 0; i < Math.min(5, dataArray.length); i++) {
                System.out.println("  " + dataArray[i]);
            }

            System.out.println("\nLast 5 entries after sorting:");
            for (int i = Math.max(0, dataArray.length - 5); i < dataArray.length; i++) {
                System.out.println("  " + dataArray[i]);
            }

            // Verify sorting
            boolean isSorted = verifySorted(dataArray);
            if (isSorted) {
                System.out.println("\n✓ File data is correctly sorted!");
            } else {
                System.out.println("\n✗ File data is NOT sorted correctly!");
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            System.out.println("Make sure " + filename + " is in the current directory.");
        }
    }

    /**
     * Load CSV file with student ID and name
     * 
     * @param filename CSV file name
     * @return ArrayList of DSAHeapEntry objects
     * @throws IOException if file cannot be read
     */
    private static ArrayList<DSAHeapEntry> loadCSV(String filename) throws IOException {
        ArrayList<DSAHeapEntry> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                // Split by comma
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    try {
                        // First part is student ID (priority), second is name (value)
                        int studentId = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        data.add(new DSAHeapEntry(studentId, name));
                    } catch (NumberFormatException e) {
                        // Skip invalid lines
                        System.out.println("Skipping invalid line: " + line);
                    }
                }
            }
        }

        br.close();
        return data;
    }

    /**
     * Verify that an array is sorted in ascending order
     * 
     * @param array Array to verify
     * @return true if sorted, false otherwise
     */
    private static boolean verifySorted(DSAHeapEntry[] array) {
        for (int i = 1; i < array.length; i++) {
            if (array[i].getPriority() < array[i - 1].getPriority()) {
                System.out.println("Sort error at index " + i + ": " +
                        array[i - 1].getPriority() + " > " + array[i].getPriority());
                return false;
            }
        }
        return true;
    }
}
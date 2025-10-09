import java.io.*;
import java.util.*;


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


    private static void testHeapSortSmall() {
        System.out.println("--- Test 2: HeapSort with Small Dataset ---");

        int[] testPriorities = { 5, 4, 1, 11, 10, 3, 2, 16, 12 };
        DSAHeapEntry[] testArray = new DSAHeapEntry[testPriorities.length];

        System.out.println("Original array:");
        for (int i = 0; i < testPriorities.length; i++) {
            testArray[i] = new DSAHeapEntry(testPriorities[i], "Value" + testPriorities[i]);
            System.out.print(testPriorities[i] + " ");
        }
        System.out.println();

        HeapSort.heapSort(testArray, testArray.length);

        System.out.println("\nSorted array:");
        for (int i = 0; i < testArray.length; i++) {
            System.out.print(testArray[i].getPriority() + " ");
        }
        System.out.println();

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

    private static void testHeapSortFromFile(String filename) {
        System.out.println("--- Test 3: HeapSort from CSV File ---");
        System.out.println("Loading file: " + filename);

        try {

            ArrayList<DSAHeapEntry> dataList = loadCSV(filename);

            if (dataList.isEmpty()) {
                System.out.println("No data loaded from file.");
                return;
            }

            System.out.println("Loaded " + dataList.size() + " entries");

            // Convert to array
            DSAHeapEntry[] dataArray = dataList.toArray(new DSAHeapEntry[0]);

            System.out.println("\nFirst 5 entries before sorting:");
            for (int i = 0; i < Math.min(5, dataArray.length); i++) {
                System.out.println("  " + dataArray[i]);
            }

            long startTime = System.currentTimeMillis();
            HeapSort.heapSort(dataArray, dataArray.length);
            long endTime = System.currentTimeMillis();

            System.out.println("\nSorting completed in " + (endTime - startTime) + " ms");

            System.out.println("\nFirst 5 entries after sorting:");
            for (int i = 0; i < Math.min(5, dataArray.length); i++) {
                System.out.println("  " + dataArray[i]);
            }

            System.out.println("\nLast 5 entries after sorting:");
            for (int i = Math.max(0, dataArray.length - 5); i < dataArray.length; i++) {
                System.out.println("  " + dataArray[i]);
            }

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

    private static ArrayList<DSAHeapEntry> loadCSV(String filename) throws IOException {
        ArrayList<DSAHeapEntry> data = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty()) {
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    try {
                        int studentId = Integer.parseInt(parts[0].trim());
                        String name = parts[1].trim();
                        data.add(new DSAHeapEntry(studentId, name));
                    } catch (NumberFormatException e) {
                        System.out.println("Skipping invalid line: " + line);
                    }
                }
            }
        }

        br.close();
        return data;
    }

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
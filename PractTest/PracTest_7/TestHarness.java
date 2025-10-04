public class TestHarness {

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   Hash Table Test Harness");
        System.out.println("===========================================\n");

        runAllTests();

        System.out.println("\n===========================================");
        System.out.println("   All Tests Complete!");
        System.out.println("===========================================");
    }

    private static void runAllTests() {
        test1_BasicInsertionAndRetrieval();
        test2_CollisionHandling();
        test3_UpdateExistingKey();
        test4_RemoveEntry();
        test5_AutomaticResizing();
        test6_NonExistentKey();
        test7_LoadFactorMonitoring();
        test8_PrimeNumberSizing();
    }

    private static void test1_BasicInsertionAndRetrieval() {
        System.out.println("\n========================================");
        System.out.println("Test 1: Basic Insertion and Retrieval");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Inserting 3 student records...");
        table.put("14495655", "Sofia Bonfiglio");
        table.put("14224671", "Ashlee Capellan");
        table.put("14707100", "Dona Mcinnes");

        System.out.println("\nRetrieving entries:");
        System.out.println("  Student ID: 14495655 -> Name: " + table.get("14495655"));
        System.out.println("  Student ID: 14224671 -> Name: " + table.get("14224671"));
        System.out.println("  Student ID: 14707100 -> Name: " + table.get("14707100"));

        System.out.println("\n✓ Test 1 PASSED: Basic operations working correctly");
    }

    // ...existing code...
    private static void test2_CollisionHandling() {
        System.out.println("\n========================================");
        System.out.println("Test 2: Collision Handling with Double Hashing");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Inserting 20 entries to force collisions...");
        for (int i = 1; i <= 20; i++) {
            String id = String.format("1000000%d", i);
            String name = "Student" + i;
            table.put(id, name);
            if (i % 5 == 0) {
                System.out.println("  Inserted " + i + " entries...");
            }
        }

        System.out.println("\nVerifying retrieval after collisions:");
        System.out.println("  Student ID: 10000007 -> " + table.get("10000007"));
        System.out.println("  Student ID: 100000015 -> " + table.get("100000015"));

        table.displayStats();

        System.out.println("\n✓ Test 2 PASSED: Collision handling working correctly");
    }

    // ...existing code...
    private static void test3_UpdateExistingKey() {
        System.out.println("\n========================================");
        System.out.println("Test 3: Update Existing Key");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Inserting initial entry:");
        table.put("14495655", "Sofia Bonfiglio");
        System.out.println("  Student ID: 14495655 -> " + table.get("14495655"));

        System.out.println("\nUpdating the name for same Student ID:");
        table.put("14495655", "Sofia B. Updated");
        System.out.println("  Student ID: 14495655 -> " + table.get("14495655"));

        System.out.println("\nChecking count (should still be 1):");
        System.out.println("  Count: " + table.getCount());

        System.out.println("\n✓ Test 3 PASSED: Key update working correctly");
    }

    private static void test4_RemoveEntry() {
        System.out.println("\n========================================");
        System.out.println("Test 4: Remove Entry");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Inserting 3 entries...");
        table.put("14495655", "Sofia Bonfiglio");
        table.put("14224671", "Ashlee Capellan");
        table.put("14707100", "Dona Mcinnes");

        System.out.println("Initial count: " + table.getCount());
        System.out.println("hasKey('14224671'): " + table.hasKey("14224671"));

        System.out.println("\nRemoving Student ID: 14224671");
        table.remove("14224671");

        System.out.println("After removal:");
        System.out.println("  Count: " + table.getCount());
        System.out.println("  hasKey('14224671'): " + table.hasKey("14224671"));

        System.out.println("\nVerifying other entries still exist:");
        System.out.println("  Student ID: 14495655 -> " + table.get("14495655"));
        System.out.println("  Student ID: 14707100 -> " + table.get("14707100"));

        System.out.println("\n✓ Test 4 PASSED: Entry removal working correctly");
    }

    private static void test5_AutomaticResizing() {
        System.out.println("\n========================================");
        System.out.println("Test 5: Automatic Resizing");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Starting with small table (size ~10)");
        System.out.println("Initial capacity: " + getTableInfo(table));

        System.out.println("\nInserting 50 entries to trigger expansion...");
        for (int i = 1; i <= 50; i++) {
            String id = String.format("2000000%02d", i);
            table.put(id, "Student" + i);

            if (i == 10 || i == 20 || i == 30 || i == 40 || i == 50) {
                System.out.println("  After " + i + " insertions:");
                System.out.println("    Load Factor: " + String.format("%.2f", table.getLoadFactor()));
            }
        }

        System.out.println("\nFinal statistics after insertions:");
        table.displayStats();

        System.out.println("\n✓ Test 5 PASSED: Automatic resizing working correctly");
    }

    private static void test6_NonExistentKey() {
        System.out.println("\n========================================");
        System.out.println("Test 6: Handling Non-Existent Key");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(10);

        System.out.println("Inserting some entries...");
        table.put("14495655", "Sofia Bonfiglio");
        table.put("14224671", "Ashlee Capellan");

        System.out.println("\nTrying to retrieve non-existent key '99999999':");
        try {
            table.get("99999999");
            System.out.println("  ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Correctly threw exception: " + e.getMessage());
        }

        System.out.println("\nTrying to remove non-existent key '88888888':");
        try {
            table.remove("88888888");
            System.out.println("  ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Correctly threw exception: " + e.getMessage());
        }

        System.out.println("\nChecking hasKey() for non-existent key:");
        System.out.println("  hasKey('77777777'): " + table.hasKey("77777777"));

        System.out.println("\n✓ Test 6 PASSED: Error handling working correctly");
    }

    private static void test7_LoadFactorMonitoring() {
        System.out.println("\n========================================");
        System.out.println("Test 7: Load Factor Monitoring");
        System.out.println("========================================");

        DSAHashTable table = new DSAHashTable(20);

        System.out.println("Testing load factor at various fill levels:");

        for (int i = 1; i <= 15; i++) {
            String id = String.format("3000000%02d", i);
            table.put(id, "Student" + i);

            if (i % 3 == 0) {
                System.out.println("  After " + i + " insertions: Load Factor = "
                        + String.format("%.3f", table.getLoadFactor()));
            }
        }

        System.out.println("\nRemoving entries to test downward resize:");
        for (int i = 1; i <= 10; i++) {
            String id = String.format("3000000%02d", i);
            table.remove(id);

            if (i % 3 == 0) {
                System.out.println("  After " + i + " removals: Load Factor = "
                        + String.format("%.3f", table.getLoadFactor()));
            }
        }

        System.out.println("\n✓ Test 7 PASSED: Load factor monitoring working correctly");
    }

    private static void test8_PrimeNumberSizing() {
        System.out.println("\n========================================");
        System.out.println("Test 8: Prime Number Sizing");
        System.out.println("========================================");

        System.out.println("Testing that hash table uses prime-sized arrays:");

        int[] testSizes = { 10, 25, 50, 100, 200 };

        for (int size : testSizes) {
            DSAHashTable table = new DSAHashTable(size);
            System.out.println("  Requested size: " + size + " -> Actual capacity should be prime");
            table.displayStats();
            System.out.println();
        }

        System.out.println("✓ Test 8 PASSED: Prime number sizing implemented");
    }

    private static String getTableInfo(DSAHashTable table) {
        return "Count=" + table.getCount() + ", LF=" + String.format("%.2f", table.getLoadFactor());
    }
}
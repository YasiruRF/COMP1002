import java.io.*;
import java.util.Scanner;

public class menu {
    private static Scanner scanner = new Scanner(System.in);
    private static DSAHashTable hashTable = null;

    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("   Hash Table Implementation - Menu");
        System.out.println("===========================================\n");

        // Initialize with default size
        hashTable = new DSAHashTable(100);

        boolean exit = false;
        while (!exit) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    createNewHashTable();
                    break;
                case 2:
                    loadCSV();
                    break;
                case 3:
                    insertEntry();
                    break;
                case 4:
                    retrieveEntry();
                    break;
                case 5:
                    removeEntry();
                    break;
                case 6:
                    checkKey();
                    break;
                case 7:
                    displayStatistics();
                    break;
                case 8:
                    exportToCSV();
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
        System.out.println("1. Create New Hash Table");
        System.out.println("2. Load CSV File");
        System.out.println("3. Insert Entry");
        System.out.println("4. Retrieve Entry");
        System.out.println("5. Remove Entry");
        System.out.println("6. Check if Key Exists");
        System.out.println("7. Display Statistics");
        System.out.println("8. Export to CSV");
        System.out.println("9. Exit");
        System.out.println("==========================");
    }

    private static void createNewHashTable() {
        System.out.println("\n--- Create New Hash Table ---");
        System.out.println("WARNING: This will erase all current data.");
        System.out.print("Are you sure you want to continue? (y/n): ");
        String confirm = scanner.nextLine().toLowerCase();

        if (confirm.equals("y")) {
            int size = getIntInput("Enter the initial size for the new hash table: ");
            if (size > 0) {
                hashTable = new DSAHashTable(size);
                System.out.println("New hash table created with an approximate initial size of " + size + ".");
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
            int duplicateCount = 0;
            int errorCount = 0;

            System.out.println("\n========================================");
            System.out.println("Loading data from " + filename + "...");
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
                        String studentId = parts[0].trim();
                        String name = parts[1].trim();

                        // Check for duplicates
                        if (hashTable.hasKey(studentId)) {
                            duplicateCount++;
                            System.out.println("Line " + lineCount + ": DUPLICATE FOUND - Student ID: "
                                    + studentId + " (Name: " + name + ") - Skipping entry");
                            errorCount++;
                        } else {
                            hashTable.put(studentId, name);
                            successCount++;

                            // Print progress every 100 entries
                            if (successCount % 100 == 0) {
                                System.out.println("Progress: " + successCount + " entries loaded successfully...");
                            }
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
            System.out.println("Duplicates found: " + duplicateCount + " (skipped)");
            System.out.println("Other errors: " + (errorCount - duplicateCount));
            System.out.println("========================================\n");

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found - " + filename);
            System.out.println("Please make sure the file exists in the current directory.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void insertEntry() {
        System.out.print("\nEnter Student ID: ");
        String key = scanner.nextLine();
        System.out.print("Enter Name: ");
        String value = scanner.nextLine();

        try {
            if (hashTable.hasKey(key)) {
                System.out.println("Student ID already exists. Updating name...");
            }
            hashTable.put(key, value);
            System.out.println("Entry inserted successfully.");
        } catch (Exception e) {
            System.out.println("Error inserting entry: " + e.getMessage());
        }
    }

    private static void retrieveEntry() {
        System.out.print("\nEnter Student ID to retrieve: ");
        String key = scanner.nextLine();

        try {
            Object value = hashTable.get(key);
            System.out.println("Student ID: " + key);
            System.out.println("Name: " + value);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeEntry() {
        System.out.print("\nEnter Student ID to remove: ");
        String key = scanner.nextLine();

        try {
            hashTable.remove(key);
            System.out.println("Entry removed successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkKey() {
        System.out.print("\nEnter Student ID to check: ");
        String key = scanner.nextLine();

        if (hashTable.hasKey(key)) {
            System.out.println("Student ID '" + key + "' exists in the hash table.");
        } else {
            System.out.println("Student ID '" + key + "' does not exist in the hash table.");
        }
    }

    private static void displayStatistics() {
        hashTable.displayStats();
    }

    private static void exportToCSV() {
        System.out.print("\nEnter output filename (e.g., output.csv): ");
        String filename = scanner.nextLine();

        hashTable.export(filename);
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
import java.util.Scanner;
import java.util.List;

public class menu {
    private static BinarySearchTree tree = new BinarySearchTree();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Binary Search Tree");

        while (true) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addNode();
                    break;
                case 2:
                    deleteNode();
                    break;
                case 3:
                    displayTree();
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("Choose an option:");
        System.out.println("1. Add node");
        System.out.println("2. Delete node");
        System.out.println("3. Display tree");
        System.out.println("4. Exit");
        System.out.print("Your choice: ");
    }

    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void addNode() {
        System.out.print("Enter key: ");
        String key = scanner.nextLine();
        System.out.print("Enter value: ");
        String value = scanner.nextLine();

        try {
            tree.insert(key, value);
            System.out.println("Node added successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteNode() {
        System.out.print("Enter key to delete: ");
        String key = scanner.nextLine();

        try {
            tree.delete(key);
            System.out.println("Node deleted successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void displayTree() {
        System.out.println("Choose traversal type:");
        System.out.println("1. Inorder (sorted)");
        System.out.println("2. Preorder");
        System.out.println("3. Postorder");
        System.out.print("Your choice: ");

        int choice = getChoice();
        List<String> keys;

        try {
            switch (choice) {
                case 1:
                    keys = tree.inorder();
                    System.out.println("Inorder traversal: " + keys);
                    break;
                case 2:
                    keys = tree.preorder();
                    System.out.println("Preorder traversal: " + keys);
                    break;
                case 3:
                    keys = tree.postorder();
                    System.out.println("Postorder traversal: " + keys);
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            System.out.println("Error displaying tree: " + e.getMessage());
        }
    }
}
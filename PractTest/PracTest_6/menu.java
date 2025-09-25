import java.util.Scanner;

public class menu {
    private DSAGraph graph;
    private Scanner scanner;

    public menu() {
        graph = new DSAGraph();
        scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=== Graph Operations Menu ===");

        boolean quit = false;
        while (!quit) {
            displayMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    addNode();
                    break;
                case 2:
                    deleteNode();
                    break;
                case 3:
                    addEdge();
                    break;
                case 4:
                    deleteEdge();
                    break;
                case 5:
                    displayAsList();
                    break;
                case 6:
                    displayAsMatrix();
                    break;
                case 7:
                    breadthFirstSearch();
                    break;
                case 8:
                    depthFirstSearch();
                    break;
                case 9:
                    quit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (!quit) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private void displayMenu() {
        System.out.println("\n--- Graph Operations ---");
        System.out.println("1. Add node");
        System.out.println("2. Delete node");
        System.out.println("3. Add edge");
        System.out.println("4. Delete edge");
        System.out.println("5. Display as List");
        System.out.println("6. Display as Matrix");
        System.out.println("7. Breadth First Search");
        System.out.println("8. Depth First Search");
        System.out.println("9. Quit");
        System.out.print("Enter your choice (1-9): ");
    }

    private int getUserChoice() {
        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine(); // Clear invalid input
            return -1;
        }
    }

    private void addNode() {
        System.out.print("Enter node label: ");
        String label = scanner.nextLine().trim();

        if (label.isEmpty()) {
            System.out.println("Label cannot be empty.");
            return;
        }

        if (graph.hasVertex(label)) {
            System.out.println("Node with label '" + label + "' already exists.");
            return;
        }

        System.out.print("Enter node value (or press Enter for default): ");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            value = label; // Use label as default value
        }

        graph.addVertex(label, value);
        System.out.println("Node '" + label + "' added successfully.");
    }

    private void deleteNode() {
        if (graph.getVertexCount() == 0) {
            System.out.println("Graph is empty. No nodes to delete.");
            return;
        }

        System.out.print("Enter node label to delete: ");
        String label = scanner.nextLine().trim();

        if (!graph.hasVertex(label)) {
            System.out.println("Node '" + label + "' does not exist.");
            return;
        }

        graph.deleteVertex(label);
        System.out.println("Node '" + label + "' deleted successfully.");
    }

    private void addEdge() {
        if (graph.getVertexCount() < 2) {
            System.out.println("Need at least 2 nodes to create an edge.");
            return;
        }

        System.out.print("Enter first node label: ");
        String label1 = scanner.nextLine().trim();

        System.out.print("Enter second node label: ");
        String label2 = scanner.nextLine().trim();

        if (!graph.hasVertex(label1)) {
            System.out.println("Node '" + label1 + "' does not exist.");
            return;
        }

        if (!graph.hasVertex(label2)) {
            System.out.println("Node '" + label2 + "' does not exist.");
            return;
        }

        if (graph.isAdjacent(label1, label2)) {
            System.out.println("Edge between '" + label1 + "' and '" + label2 + "' already exists.");
            return;
        }

        graph.addEdge(label1, label2);
        System.out.println("Edge between '" + label1 + "' and '" + label2 + "' added successfully.");
    }

    private void deleteEdge() {
        if (graph.getEdgeCount() == 0) {
            System.out.println("Graph has no edges to delete.");
            return;
        }

        System.out.print("Enter first node label: ");
        String label1 = scanner.nextLine().trim();

        System.out.print("Enter second node label: ");
        String label2 = scanner.nextLine().trim();

        if (!graph.hasVertex(label1)) {
            System.out.println("Node '" + label1 + "' does not exist.");
            return;
        }

        if (!graph.hasVertex(label2)) {
            System.out.println("Node '" + label2 + "' does not exist.");
            return;
        }

        if (!graph.isAdjacent(label1, label2)) {
            System.out.println("No edge exists between '" + label1 + "' and '" + label2 + "'.");
            return;
        }

        graph.deleteEdge(label1, label2);
        System.out.println("Edge between '" + label1 + "' and '" + label2 + "' deleted successfully.");
    }

    private void displayAsList() {
        if (graph.getVertexCount() == 0) {
            System.out.println("Graph is empty.");
            return;
        }

        System.out.println("\n--- Adjacency List ---");
        graph.displayAsList();
    }

    private void displayAsMatrix() {
        if (graph.getVertexCount() == 0) {
            System.out.println("Graph is empty.");
            return;
        }

        System.out.println("\n--- Adjacency Matrix ---");
        graph.displayAsMatrix();
    }

    private void breadthFirstSearch() {
        if (graph.getVertexCount() == 0) {
            System.out.println("Graph is empty.");
            return;
        }

        System.out.println("\n--- Breadth First Search ---");
        DSALinkedList result = graph.breadthFirstSearch();
        displayTraversal(result);
    }

    private void depthFirstSearch() {
        if (graph.getVertexCount() == 0) {
            System.out.println("Graph is empty.");
            return;
        }

        System.out.println("\n--- Depth First Search ---");
        DSALinkedList result = graph.depthFirstSearch();
        displayTraversal(result);
    }

    private void displayTraversal(DSALinkedList traversal) {
        if (traversal.isEmpty()) {
            System.out.println("No traversal edges found.");
            return;
        }

        System.out.println("Traversal edges:");
        Object[] traversalArray = traversal.toArray();
        for (int i = 0; i < traversalArray.length; i += 2) {
            if (i + 1 < traversalArray.length) {
                String from = (String) traversalArray[i];
                String to = (String) traversalArray[i + 1];
                System.out.println(from + " -> " + to);
            }
        }
    }

    public static void main(String[] args) {
        menu menu = new menu();
        menu.run();
    }
}
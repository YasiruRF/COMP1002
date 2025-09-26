public class TestHarness {
    public static void main(String[] args) {
        System.out.println("=== Graph Implementation Test ===\n");

        // Test basic graph operations
        testBasicOperations();

        // Test with the graphs from the practical
        testGraph1();
        testGraph2();

        System.out.println("=== All Tests Completed ===");
    }

    private static void testBasicOperations() {
        System.out.println("--- Testing Basic Operations ---");
        DSAGraph graph = new DSAGraph();

        // Add vertices
        graph.addVertex("A", "Value A");
        graph.addVertex("B", "Value B");
        graph.addVertex("C", "Value C");

        System.out.println("Added vertices A, B, C");
        System.out.println("Vertex count: " + graph.getVertexCount());

        // Add edges
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");

        System.out.println("Added edges A-B, A-C");
        System.out.println("Edge count: " + graph.getEdgeCount());

        // Test adjacency
        System.out.println("A adjacent to B: " + graph.isAdjacent("A", "B"));
        System.out.println("B adjacent to C: " + graph.isAdjacent("B", "C"));

        // Display as list
        System.out.println("\nAdjacency List:");
        graph.displayAsList();

        // Display as matrix
        System.out.println("\nAdjacency Matrix:");
        graph.displayAsMatrix();

        System.out.println();
    }

    private static void testGraph1() {
        System.out.println("--- Testing Graph 1 (From Practical) ---");
        DSAGraph graph = new DSAGraph();

        // Add vertices
        graph.addVertex("A", "A");
        graph.addVertex("B", "B");
        graph.addVertex("C", "C");
        graph.addVertex("D", "D");
        graph.addVertex("E", "E");
        graph.addVertex("F", "F");
        graph.addVertex("G", "G");

        // Edges from image (Graph 1)
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("A", "D");
        graph.addEdge("B", "E");
        graph.addEdge("D", "F");
        graph.addEdge("E", "F"); // Extra edge present in image between E-F
        graph.addEdge("F", "G");

        System.out.println("Graph 1 - Adjacency List:");
        graph.displayAsList();

        System.out.println("\nGraph 1 - Adjacency Matrix:");
        graph.displayAsMatrix();

        System.out.println("\nBreadth First Search:");
        DSALinkedList bfsResult = graph.breadthFirstSearch();
        displayTraversal(bfsResult);

        System.out.println("\nDepth First Search:");
        DSALinkedList dfsResult = graph.depthFirstSearch();
        displayTraversal(dfsResult);

        System.out.println();
    }

    private static void testGraph2() {
        System.out.println("--- Testing Graph 2 (From Practical) ---");
        DSAGraph graph = new DSAGraph();

        // Add vertices
        graph.addVertex("A", "A");
        graph.addVertex("B", "B");
        graph.addVertex("C", "C");
        graph.addVertex("D", "D");
        graph.addVertex("E", "E");
        graph.addVertex("F", "F");
        graph.addVertex("G", "G");
        graph.addVertex("H", "H");
        graph.addVertex("I", "I");
        graph.addVertex("J", "J");

        // Edges from image (Graph 2)
        graph.addEdge("A", "B");
        graph.addEdge("A", "C");
        graph.addEdge("A", "D");
        graph.addEdge("B", "E");
        graph.addEdge("E", "G");
        graph.addEdge("G", "J");
        graph.addEdge("D", "H");
        graph.addEdge("H", "J");
        graph.addEdge("C", "F");
        graph.addEdge("F", "I");
        graph.addEdge("I", "J"); // I-J edge is visible in image for full connectivity

        System.out.println("Graph 2 - Adjacency List:");
        graph.displayAsList();

        System.out.println("\nGraph 2 - Adjacency Matrix:");
        graph.displayAsMatrix();

        System.out.println("\nBreadth First Search:");
        DSALinkedList bfsResult = graph.breadthFirstSearch();
        displayTraversal(bfsResult);

        System.out.println("\nDepth First Search:");
        DSALinkedList dfsResult = graph.depthFirstSearch();
        displayTraversal(dfsResult);

        System.out.println();
    }

    private static void displayTraversal(DSALinkedList traversal) {
        if (traversal.isEmpty()) {
            System.out.println("Empty traversal");
            return;
        }
        Object[] traversalArray = traversal.toArray();
        for (int i = 0; i < traversalArray.length; i += 2) {
            if (i + 1 < traversalArray.length) {
                String from = (String) traversalArray[i];
                String to = (String) traversalArray[i + 1];
                System.out.println(from + " -> " + to);
            }
        }
    }
}

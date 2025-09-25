public class TestHarness {
    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();

        System.out.println("=== BST Test Harness ===");

        // Test 1: Insert some nodes
        System.out.println("\n1. Inserting nodes...");
        tree.insert("dog", "Krypto");
        tree.insert("cat", "Garfield");
        tree.insert("fish", "Nemo");
        tree.insert("bird", "Eagly");
        tree.insert("hamster", "Hammy");
        System.out.println("Inserted: some animals");

        // Test 2: Display traversals
        System.out.println("\n2. Tree traversals:");
        System.out.println("Inorder:   " + tree.inorder());
        System.out.println("Preorder:  " + tree.preorder());
        System.out.println("Postorder: " + tree.postorder());

        // Test 3: Find nodes
        System.out.println("\n3. Finding nodes:");
        try {
            System.out.println("dog = " + tree.find("dog"));
            System.out.println("cat = " + tree.find("cat"));
        } catch (Exception e) {
            System.out.println("Find error: " + e.getMessage());
        }

        // Test 4: Tree height
        System.out.println("\n4. Tree height: " + tree.height());

        // Test 5: Delete a node
        System.out.println("\n5. Deleting 'dog'...");
        try {
            tree.delete("dog");
            System.out.println("After deletion: " + tree.inorder());
        } catch (Exception e) {
            System.out.println("Delete error: " + e.getMessage());
        }

        // Test 6: Try to find deleted node
        System.out.println("\n6. Trying to find deleted node 'dog':");
        try {
            tree.find("dog");
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("\n=== Tests Complete ===");
    }
}
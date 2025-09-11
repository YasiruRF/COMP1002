public class TestHarness {
    public static void main(String[] args) {

        int iNumPassed = 0;
        int iNumTests = 0;

        System.out.println("\nTesting DSAStack");
        System.out.println("================");

        // TEST 1: Stack Push and Pop
        try {
            iNumTests++;
            System.out.print("Stack push and pop operations: ");
            DSAStack stack = new DSAStack(5);

            // Test push
            stack.push(10);
            stack.push(20);
            stack.push(30);

            // Test count
            if (stack.getCount() != 3)
                throw new IllegalArgumentException("Count should be 3");

            // Test top
            if (!stack.top().equals(30))
                throw new IllegalArgumentException("Top should be 30");

            // Test pop
            if (!stack.pop().equals(30))
                throw new IllegalArgumentException("Pop should return 30");

            if (!stack.pop().equals(20))
                throw new IllegalArgumentException("Pop should return 20");

            if (stack.getCount() != 1)
                throw new IllegalArgumentException("Count should be 1");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 2: Stack Empty and Full conditions
        try {
            iNumTests++;
            System.out.print("Stack empty and full conditions: ");
            DSAStack stack = new DSAStack(2);

            // Test empty
            if (!stack.isEmpty())
                throw new IllegalArgumentException("New stack should be empty");

            // Fill stack
            stack.push("A");
            stack.push("B");

            // Test full
            if (!stack.isFull())
                throw new IllegalArgumentException("Stack should be full");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        System.out.println("\nTesting ShufflingQueue");
        System.out.println("======================");

        // TEST 3: ShufflingQueue Enqueue and Dequeue
        try {
            iNumTests++;
            System.out.print("ShufflingQueue enqueue and dequeue operations: ");
            ShufflingQueue queue = new ShufflingQueue(4);

            // Test enqueue
            queue.enqueue("First");
            queue.enqueue("Second");
            queue.enqueue("Third");

            // Test count
            if (queue.getCount() != 3)
                throw new IllegalArgumentException("Count should be 3");

            // Test peek
            if (!queue.peek().equals("First"))
                throw new IllegalArgumentException("Peek should return First");

            // Test dequeue
            if (!queue.dequeue().equals("First"))
                throw new IllegalArgumentException("Dequeue should return First");

            if (!queue.dequeue().equals("Second"))
                throw new IllegalArgumentException("Dequeue should return Second");

            if (queue.getCount() != 1)
                throw new IllegalArgumentException("Count should be 1");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        System.out.println("\nTesting CircularQueue");
        System.out.println("=====================");

        // TEST 4: CircularQueue Basic Operations
        try {
            iNumTests++;
            System.out.print("CircularQueue basic operations: ");
            CircularQueue queue = new CircularQueue(3);

            // Test enqueue
            queue.enqueue(100);
            queue.enqueue(200);
            queue.enqueue(300);

            // Test full
            if (!queue.isFull())
                throw new IllegalArgumentException("Queue should be full");

            // Test dequeue
            if (!queue.dequeue().equals(100))
                throw new IllegalArgumentException("Dequeue should return 100");

            // Test circular behavior
            queue.enqueue(400);

            if (!queue.peek().equals(200))
                throw new IllegalArgumentException("Peek should return 200");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 5: CircularQueue Wrap Around
        try {
            iNumTests++;
            System.out.print("CircularQueue wrap around behavior: ");
            CircularQueue queue = new CircularQueue(3);

            // Fill queue
            queue.enqueue("A");
            queue.enqueue("B");
            queue.enqueue("C");

            // Dequeue two elements
            queue.dequeue(); // Remove A
            queue.dequeue(); // Remove B

            // Add two more to test wrap around
            queue.enqueue("D");
            queue.enqueue("E");

            // Should have C, D, E in queue
            if (!queue.dequeue().equals("C"))
                throw new IllegalArgumentException("Should dequeue C");
            if (!queue.dequeue().equals("D"))
                throw new IllegalArgumentException("Should dequeue D");
            if (!queue.dequeue().equals("E"))
                throw new IllegalArgumentException("Should dequeue E");

            // Test empty - using hand-built isEmpty() function
            if (!queue.isEmpty())
                throw new IllegalArgumentException("Queue should be empty");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        System.out.println("\nTesting EquationSolver");
        System.out.println("======================");

        // TEST 6: Simple Arithmetic
        try {
            iNumTests++;
            System.out.print("Simple arithmetic (2 + 3 * 4): ");
            EquationSolver solver = new EquationSolver();
            double result = solver.solve("2 + 3 * 4");
            if (Math.abs(result - 14.0) > 0.001)
                throw new IllegalArgumentException("Expected 14.0, got " + result);

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 7: Parentheses
        try {
            iNumTests++;
            System.out.print("Parentheses handling (( 2 + 3 ) * 4): ");
            EquationSolver solver = new EquationSolver();
            double result = solver.solve("( 2 + 3 ) * 4");
            if (Math.abs(result - 20.0) > 0.001)
                throw new IllegalArgumentException("Expected 20.0, got " + result);

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 8: Complex Expression
        try {
            iNumTests++;
            System.out.print("Complex expression (( 10 + 2 ) * ( 5 - 3 )): ");
            EquationSolver solver = new EquationSolver();
            double result = solver.solve("( 10 + 2 ) * ( 5 - 3 )");
            if (Math.abs(result - 24.0) > 0.001)
                throw new IllegalArgumentException("Expected 24.0, got " + result);

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 9: Division and Subtraction Order
        try {
            iNumTests++;
            System.out.print("Division and subtraction order (8 / 2 / 2): ");
            EquationSolver solver = new EquationSolver();
            double result = solver.solve("8 / 2 / 2");
            if (Math.abs(result - 2.0) > 0.001)
                throw new IllegalArgumentException("Expected 2.0, got " + result);

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        // TEST 10: Polymorphism Test
        try {
            iNumTests++;
            System.out.print("Polymorphism (DSAQueue reference to CircularQueue): ");

            DSAQueue queue = new CircularQueue(3); // Polymorphic reference
            queue.enqueue("Test1");
            queue.enqueue("Test2");

            if (!queue.dequeue().equals("Test1"))
                throw new IllegalArgumentException("Polymorphism failed");

            if (queue.getCount() != 1)
                throw new IllegalArgumentException("Count should be 1");

            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED: " + e.getMessage());
        }

        System.out.println("\nNumber PASSED: " + iNumPassed + "/" + iNumTests
                + " -> " + (iNumPassed * 100 / iNumTests) + "%");
    }
}
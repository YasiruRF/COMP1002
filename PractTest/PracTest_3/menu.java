import java.util.Scanner;

public class menu {
    private static DSAStack stack;
    private static DSAQueue shufflingQueue;
    private static DSAQueue circularQueue;
    private static EquationSolver solver;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Initialize data structures
        initializeDSA();

        while (running) {
            System.out.println("\n--- Data Structures Menu ---");
            System.out.println("1. Stack Operations");
            System.out.println("2. Shuffling Queue Operations");
            System.out.println("3. Circular Queue Operations");
            System.out.println("4. Equation Solver");
            System.out.println("5. Demonstrate Polymorphism");
            System.out.println("6. Reset All Data Structures");
            System.out.println("7. Display All Data Structures");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 0:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                case 1:
                    Stack(scanner);
                    break;
                case 2:
                    Queue(scanner, "Shuffling Queue", shufflingQueue);
                    break;
                case 3:
                    Queue(scanner, "Circular Queue", circularQueue);
                    break;
                case 4:
                    equationSolver(scanner);
                    break;
                case 5:
                    polySomething();
                    break;
                case 6:
                    initializeDSA();
                    System.out.println("All data structures have been reset.");
                    break;
                case 7:
                    displayDSA();
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }

        scanner.close();
    }

    private static void initializeDSA() {
        int capacity = 10; // Default capacity
        stack = new DSAStack(capacity);
        shufflingQueue = new ShufflingQueue(capacity);
        circularQueue = new CircularQueue(capacity);
        solver = new EquationSolver();
    }

    private static void Stack(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Stack Operations ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek (Top)");
            System.out.println("4. Check if Empty");
            System.out.println("5. Check if Full");
            System.out.println("6. Get Count");
            System.out.println("7. Display Stack");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 0:
                        backToMain = true;
                        break;
                    case 1:
                        System.out.print("Enter value to push: ");
                        String pushValue = scanner.nextLine();
                        stack.push(pushValue);
                        System.out.println("Pushed: " + pushValue);
                        break;
                    case 2:
                        Object popValue = stack.pop();
                        System.out.println("Popped: " + popValue);
                        break;
                    case 3:
                        Object topValue = stack.top();
                        System.out.println("Top: " + topValue);
                        break;
                    case 4:
                        System.out.println("Is Empty: " + stack.isEmpty());
                        break;
                    case 5:
                        System.out.println("Is Full: " + stack.isFull());
                        break;
                    case 6:
                        System.out.println("Count: " + stack.getCount());
                        break;
                    case 7:
                        stack.displayStack();
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void Queue(Scanner scanner, String queueType, DSAQueue queue) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- " + queueType + " Operations ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Check if Empty");
            System.out.println("5. Check if Full");
            System.out.println("6. Get Count");
            System.out.println("7. Display Queue");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 0:
                        backToMain = true;
                        break;
                    case 1:
                        System.out.print("Enter value to enqueue: ");
                        String enqueueValue = scanner.nextLine();
                        queue.enqueue(enqueueValue);
                        System.out.println("Enqueued: " + enqueueValue);
                        break;
                    case 2:
                        Object dequeueValue = queue.dequeue();
                        System.out.println("Dequeued: " + dequeueValue);
                        break;
                    case 3:
                        Object peekValue = queue.peek();
                        System.out.println("Front: " + peekValue);
                        break;
                    case 4:
                        System.out.println("Is Empty: " + queue.isEmpty());
                        break;
                    case 5:
                        System.out.println("Is Full: " + queue.isFull());
                        break;
                    case 6:
                        System.out.println("Count: " + queue.getCount());
                        break;
                    case 7:
                        queue.displayQueue();
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void equationSolver(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Equation Solver ---");
            System.out.println("1. Solve Equation");
            System.out.println("2. Show Postfix Conversion");
            System.out.println("3. Try Sample Equations");
            System.out.println("0. Back to Main Menu");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 0:
                        backToMain = true;
                        break;
                    case 1:
                        System.out.print("Enter equation (with spaces between operators): ");
                        String equation = scanner.nextLine();
                        long startTime = System.nanoTime();
                        double result = solver.solve(equation);
                        long endTime = System.nanoTime();
                        long elapsedTime = endTime - startTime;
                        System.out.println("Result: " + result);
                        System.out.println("Execution time: " + elapsedTime + " ns");
                        break;
                    case 2:
                        System.out.print("Enter equation to see postfix conversion: ");
                        String eqForPostfix = scanner.nextLine();
                        System.out.println("Original: " + eqForPostfix);
                        solver.displayPostfix(eqForPostfix);
                        break;
                    case 3:
                        sampleEquation();
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void sampleEquation() {
        System.out.println("\n--- Sample Equations ---");
        String[] samples = {
                "2 + 3 * 4",
                "( 2 + 3 ) * 4",
                "10 - 5 + 2",
                "8 / 2 / 2",
                "( 10 + 2 ) * ( 5 - 3 )",
                "3 + 4 * 2 / ( 1 - 5 )"
        };

        for (String equation : samples) {
            try {
                System.out.println("\nEquation: " + equation);
                solver.displayPostfix(equation);
                double result = solver.solve(equation);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void polySomething() {
        System.out.println("\n--- Polymorphism Demonstration ---");

        DSAQueue queue1 = new ShufflingQueue(5);
        DSAQueue queue2 = new CircularQueue(5);

        DSAQueue[] queues = { queue1, queue2 };
        String[] types = { "ShufflingQueue", "CircularQueue" };

        for (int i = 0; i < queues.length; i++) {
            System.out.println("\nTesting " + types[i] + " through DSAQueue reference:");
            DSAQueue queue = queues[i];

            // Same operations, different implementations
            queue.enqueue("First");
            queue.enqueue("Second");
            queue.enqueue("Third");

            System.out.println("After enqueuing First, Second, Third:");
            queue.displayQueue();

            System.out.println("Dequeued: " + queue.dequeue());
            queue.displayQueue();

            queue.enqueue("Fourth");
            System.out.println("After enqueuing Fourth:");
            queue.displayQueue();

            System.out.println("Count: " + queue.getCount());
        }

        System.out.println("\nPolymorphism allows the same code to work with different implementations!");
    }

    private static void displayDSA() {
        System.out.println("\n--- Current State of All Data Structures ---");

        System.out.println("\nStack:");
        stack.displayStack();
        System.out.println("Count: " + stack.getCount() + ", Empty: " + stack.isEmpty() + ", Full: " + stack.isFull());

        System.out.println("\nShuffling Queue:");
        shufflingQueue.displayQueue();
        System.out.println("Count: " + shufflingQueue.getCount() + ", Empty: " + shufflingQueue.isEmpty() + ", Full: "
                + shufflingQueue.isFull());

        System.out.println("\nCircular Queue:");
        circularQueue.displayQueue();
        System.out.println("Count: " + circularQueue.getCount() + ", Empty: " + circularQueue.isEmpty() + ", Full: "
                + circularQueue.isFull());
    }
}
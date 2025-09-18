import java.util.Scanner;

public class menu {
    private static DSALinkedList linkedList;
    private static DSAStack stack;
    private static DSAQueue queue;
    private static DSASimpleLinkedList simpleList;
    private static DSADoubleLinkedList doubleList;
    private static DSADoublyLinkedList doublyList;
    private static DSADoublyEndedDoubleLinkedList doublyEndedList;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Initialize data structures
        initializeDataStructures();

        while (running) {
            System.out.println("\n========================================");
            System.out.println("        DATA STRUCTURES MENU");
            System.out.println("========================================");
            System.out.println("1. Stack Operations (Linked List Based)");
            System.out.println("2. Queue Operations (Linked List Based)");
            System.out.println("3. Simple Linked List Operations");
            System.out.println("4. Double Linked List Operations");
            System.out.println("5. Doubly Linked List Operations");
            System.out.println("6. Doubly Ended Double Linked List Operations");
            System.out.println("7. Reset All Data Structures");
            System.out.println("8. Display All Data Structures");
            System.out.println("0. Exit");
            System.out.println("========================================");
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
                    System.out.println("Bye!");
                    running = false;
                    break;
                case 1:
                    stackOperations(scanner);
                    break;
                case 2:
                    queueOperations(scanner);
                    break;
                case 3:
                    simpleListOperations(scanner);
                    break;
                case 4:
                    doubleListOperations(scanner);
                    break;
                case 6:
                    doublyListOperations(scanner);
                    break;
                case 7:
                    doublyEndedListOperations(scanner);
                    break;
                case 8:
                    initializeDataStructures();
                    System.out.println("All data structures have been reset.");
                    break;
                case 11:
                    displayAllDataStructures();
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private static void initializeDataStructures() {
        linkedList = new DSALinkedList();
        stack = new DSAStack();
        queue = new DSAQueue();
        simpleList = new DSASimpleLinkedList();
        doubleList = new DSADoubleLinkedList();
        doublyList = new DSADoublyLinkedList();
        doublyEndedList = new DSADoublyEndedDoubleLinkedList();
    }

    private static void stackOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Stack Operations (Linked List Based) ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Top (Peek)");
            System.out.println("4. Check if Empty");
            System.out.println("5. Get Count");
            System.out.println("6. Display Stack");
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
                        System.out.println("Count: " + stack.getCount());
                        break;
                    case 6:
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

    private static void queueOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Queue Operations (Linked List Based) ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Check if Empty");
            System.out.println("5. Get Count");
            System.out.println("6. Display Queue");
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
                        System.out.println("Count: " + queue.getCount());
                        break;
                    case 6:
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

    private static void simpleListOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Simple Linked List Operations ---");
            System.out.println("1. Insert First");
            System.out.println("2. Insert Last");
            System.out.println("3. Remove First");
            System.out.println("4. Remove Last");
            System.out.println("5. Peek First");
            System.out.println("6. Peek Last");
            System.out.println("7. Check if Empty");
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
                        System.out.print("Enter value to insert first: ");
                        String firstValue = scanner.nextLine();
                        simpleList.insertFirst(firstValue);
                        System.out.println("Inserted first: " + firstValue);
                        break;
                    case 2:
                        System.out.print("Enter value to insert last: ");
                        String lastValue = scanner.nextLine();
                        simpleList.insertLast(lastValue);
                        System.out.println("Inserted last: " + lastValue);
                        break;
                    case 3:
                        Object removedFirst = simpleList.removeFirst();
                        System.out.println("Removed first: " + removedFirst);
                        break;
                    case 4:
                        Object removedLast = simpleList.removeLast();
                        System.out.println("Removed last: " + removedLast);
                        break;
                    case 5:
                        Object firstPeek = simpleList.peekFirst();
                        System.out.println("First element: " + firstPeek);
                        break;
                    case 6:
                        Object lastPeek = simpleList.peekLast();
                        System.out.println("Last element: " + lastPeek);
                        break;
                    case 7:
                        System.out.println("Is Empty: " + simpleList.isEmpty());
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void doubleListOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Double Linked List Operations ---");
            System.out.println("1. Insert First");
            System.out.println("2. Insert Last");
            System.out.println("3. Remove First");
            System.out.println("4. Remove Last");
            System.out.println("5. Peek First");
            System.out.println("6. Peek Last");
            System.out.println("7. Check if Empty");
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
                        System.out.print("Enter value to insert first: ");
                        String firstValue = scanner.nextLine();
                        doubleList.insertFirst(firstValue);
                        System.out.println("Inserted first: " + firstValue);
                        break;
                    case 2:
                        System.out.print("Enter value to insert last: ");
                        String lastValue = scanner.nextLine();
                        doubleList.insertLast(lastValue);
                        System.out.println("Inserted last: " + lastValue);
                        break;
                    case 3:
                        Object removedFirst = doubleList.removeFirst();
                        System.out.println("Removed first: " + removedFirst);
                        break;
                    case 4:
                        Object removedLast = doubleList.removeLast();
                        System.out.println("Removed last: " + removedLast);
                        break;
                    case 5:
                        Object firstPeek = doubleList.peekFirst();
                        System.out.println("First element: " + firstPeek);
                        break;
                    case 6:
                        Object lastPeek = doubleList.peekLast();
                        System.out.println("Last element: " + lastPeek);
                        break;
                    case 7:
                        System.out.println("Is Empty: " + doubleList.isEmpty());
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void doublyListOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Doubly Linked List Operations ---");
            System.out.println("1. Insert First");
            System.out.println("2. Insert Last");
            System.out.println("3. Remove First");
            System.out.println("4. Remove Last");
            System.out.println("5. Peek First");
            System.out.println("6. Peek Last");
            System.out.println("7. Check if Empty");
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
                        System.out.print("Enter value to insert first: ");
                        String firstValue = scanner.nextLine();
                        doublyList.insertFirst(firstValue);
                        System.out.println("Inserted first: " + firstValue);
                        break;
                    case 2:
                        System.out.print("Enter value to insert last: ");
                        String lastValue = scanner.nextLine();
                        doublyList.insertLast(lastValue);
                        System.out.println("Inserted last: " + lastValue);
                        break;
                    case 3:
                        Object removedFirst = doublyList.removeFirst();
                        System.out.println("Removed first: " + removedFirst);
                        break;
                    case 4:
                        Object removedLast = doublyList.removeLast();
                        System.out.println("Removed last: " + removedLast);
                        break;
                    case 5:
                        Object firstPeek = doublyList.peekFirst();
                        System.out.println("First element: " + firstPeek);
                        break;
                    case 6:
                        Object lastPeek = doublyList.peekLast();
                        System.out.println("Last element: " + lastPeek);
                        break;
                    case 7:
                        System.out.println("Is Empty: " + doublyList.isEmpty());
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void doublyEndedListOperations(Scanner scanner) {
        boolean backToMain = false;

        while (!backToMain) {
            System.out.println("\n--- Doubly Ended Double Linked List Operations ---");
            System.out.println("1. Insert First");
            System.out.println("2. Insert Last");
            System.out.println("3. Remove First");
            System.out.println("4. Remove Last");
            System.out.println("5. Peek First");
            System.out.println("6. Peek Last");
            System.out.println("7. Check if Empty");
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
                        System.out.print("Enter value to insert first: ");
                        String firstValue = scanner.nextLine();
                        doublyEndedList.insertFirst(firstValue);
                        System.out.println("Inserted first: " + firstValue);
                        break;
                    case 2:
                        System.out.print("Enter value to insert last: ");
                        String lastValue = scanner.nextLine();
                        doublyEndedList.insertLast(lastValue);
                        System.out.println("Inserted last: " + lastValue);
                        break;
                    case 3:
                        Object removedFirst = doublyEndedList.removeFirst();
                        System.out.println("Removed first: " + removedFirst);
                        break;
                    case 4:
                        Object removedLast = doublyEndedList.removeLast();
                        System.out.println("Removed last: " + removedLast);
                        break;
                    case 5:
                        Object firstPeek = doublyEndedList.peekFirst();
                        System.out.println("First element: " + firstPeek);
                        break;
                    case 6:
                        Object lastPeek = doublyEndedList.peekLast();
                        System.out.println("Last element: " + lastPeek);
                        break;
                    case 7:
                        System.out.println("Is Empty: " + doublyEndedList.isEmpty());
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayAllDataStructures() {
        System.out.println("    CURRENT STATE OF ALL DATA STRUCTURES");

        System.out.println("\n1. DSALinkedList:");
        linkedList.displayList();
        System.out.println("   Count: " + linkedList.getCount() + ", Empty: " + linkedList.isEmpty());

        System.out.println("\n2. Stack (Linked List Based):");
        stack.displayStack();
        System.out.println("   Count: " + stack.getCount() + ", Empty: " + stack.isEmpty());

        System.out.println("\n3. Queue (Linked List Based):");
        queue.displayQueue();
        System.out.println("   Count: " + queue.getCount() + ", Empty: " + queue.isEmpty());

        System.out.println("\n4. Simple Linked List:");
        System.out.println("   Empty: " + simpleList.isEmpty());
        try {
            if (!simpleList.isEmpty()) {
                System.out.println("   First: " + simpleList.peekFirst());
                System.out.println("   Last: " + simpleList.peekLast());
            }
        } catch (Exception e) {
            System.out.println("   Error accessing elements: " + e.getMessage());
        }

        System.out.println("\n5. Double Linked List:");
        System.out.println("   Empty: " + doubleList.isEmpty());
        try {
            if (!doubleList.isEmpty()) {
                System.out.println("   First: " + doubleList.peekFirst());
                System.out.println("   Last: " + doubleList.peekLast());
            }
        } catch (Exception e) {
            System.out.println("   Error accessing elements: " + e.getMessage());
        }

        System.out.println("\n6. Doubly Linked List:");
        System.out.println("   Empty: " + doublyList.isEmpty());
        try {
            if (!doublyList.isEmpty()) {
                System.out.println("   First: " + doublyList.peekFirst());
                System.out.println("   Last: " + doublyList.peekLast());
            }
        } catch (Exception e) {
            System.out.println("   Error accessing elements: " + e.getMessage());
        }

        System.out.println("\n7. Doubly Ended Double Linked List:");
        System.out.println("   Empty: " + doublyEndedList.isEmpty());
        try {
            if (!doublyEndedList.isEmpty()) {
                System.out.println("   First: " + doublyEndedList.peekFirst());
                System.out.println("   Last: " + doublyEndedList.peekLast());
            }
        } catch (Exception e) {
            System.out.println("   Error accessing elements: " + e.getMessage());
        }
    }
}
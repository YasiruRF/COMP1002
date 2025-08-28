import java.util.Scanner;

public class menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Prac2 prac = new Prac2();
        boolean running = true;

        while (running) {
            System.out.println("\n--- Algorithm Menu ---");
            System.out.println("1. Iterative Factorial");
            System.out.println("2. Recursive Factorial");
            System.out.println("3. Iterative Fibonacci");
            System.out.println("4. Recursive Fibonacci");
            System.out.println("5. Recursive Fibonacci (Optimized)");
            System.out.println("6. GCD");
            System.out.println("7. Decimal Converter");
            System.out.println("8. Tower of Hanoi");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                continue;
            }

            long startTime, endTime, elapsedTime;

            switch (choice) {
                case 0:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                case 1:
                    int n1 = getNonNegativeInt(scanner, "Enter n (non-negative integer): ");
                    startTime = System.nanoTime();
                    long factIter = prac.calcNFactorial(n1);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Iterative factorial: " + factIter);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 2:
                    int n2 = getNonNegativeInt(scanner, "Enter n (non-negative integer): ");
                    startTime = System.nanoTime();
                    long factRec = prac.calcNFactorialRecursive(n2);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Recursive factorial: " + factRec);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 3:
                    int n3 = getNonNegativeInt(scanner, "Enter n (non-negative integer): ");
                    startTime = System.nanoTime();
                    long fibIter = prac.fibInterative(n3);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Iterative Fibonacci: " + fibIter);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 4:
                    int n4 = getNonNegativeInt(scanner, "Enter n (non-negative integer): ");
                    startTime = System.nanoTime();
                    long fibRec = prac.fibRecursive(n4);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Recursive Fibonacci: " + fibRec);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 5:
                    int n5 = getNonNegativeInt(scanner, "Enter n (non-negative integer): ");
                    startTime = System.nanoTime();
                    long fibOpt = prac.fibRecursiveOptimised(n5);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Optimized Recursive Fibonacci: " + fibOpt);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 6:
                    int a = getNonNegativeInt(scanner, "Enter a (non-negative integer): ");
                    int b = getNonNegativeInt(scanner, "Enter b (non-negative integer): ");
                    startTime = System.nanoTime();
                    int gcd = Prac2.gcd(a, b);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("GCD of " + a + " and " + b + " is: " + gcd);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 7:
                    int decimal = getNonNegativeInt(scanner, "Enter decimal number (non-negative integer): ");
                    int base = getIntInRange(scanner, "Enter base (2-16): ", 2, 16);
                    startTime = System.nanoTime();
                    String converted = Prac2.converter(decimal, base);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Decimal " + decimal + " in base " + base + " is: " + converted);
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                case 8:
                    int nHanoi = getPositiveInt(scanner, "Enter number of disks (n, positive integer): ");
                    System.out.println("Tower of Hanoi moves:");
                    startTime = System.nanoTime();
                    Prac2.towerofHanoi(nHanoi, 1, 3, 1);
                    endTime = System.nanoTime();
                    elapsedTime = endTime - startTime;
                    System.out.println("Execution time: " + elapsedTime + " ns");
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }

        scanner.close();
    }

    // Non-negative input using recursion
    public static int getNonNegativeInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine());
            if (value >= 0) {
                return value;
            } else {
                System.out.println("Input must be non-negative.");
                return getNonNegativeInt(scanner, prompt);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a non-negative integer.");
            return getNonNegativeInt(scanner, prompt);
        }
    }

    // Positive input using recursion
    public static int getPositiveInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine());
            if (value > 0) {
                return value;
            } else {
                System.out.println("Input must be a positive integer.");
                return getPositiveInt(scanner, prompt);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a positive integer.");
            return getPositiveInt(scanner, prompt);
        }
    }

    // Input in range using recursion
    public static int getIntInRange(Scanner scanner, String prompt, int min, int max) {
        System.out.print(prompt);
        try {
            int value = Integer.parseInt(scanner.nextLine());
            if (value >= min && value <= max) {
                return value;
            } else {
                System.out.println("Input must be between " + min + " and " + max + ".");
                return getIntInRange(scanner, prompt, min, max);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter an integer between " + min + " and " + max + ".");
            return getIntInRange(scanner, prompt, min, max);
        }
    }
}
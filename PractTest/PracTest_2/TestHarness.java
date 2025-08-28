public class TestHarness {
    public static void main(String[] args) {
        // VARIABLES
        int iNumPassed = 0;
        int iNumTests = 0;

        int factorialN = 5;
        int fibonacciN = 7;

        int gcdA = 24;
        int gcdB = 3;

        int decimalToConvert = 255;
        int baseToConvert = 16;

        int hanoiN = 3;

        Prac2 prac = new Prac2();

        System.out.println("\nTesting Factorial Methods");
        System.out.println("========================");

        // TEST 1: Iterative Factorial
        try {
            iNumTests++;
            System.out.print("Iterative factorial of " + factorialN + ": ");
            Long result = prac.calcNFactorial(factorialN);
            if (result != 120)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        // TEST 2: Recursive Factorial
        try {
            iNumTests++;
            System.out.print("Recursive factorial of " + factorialN + ": ");
            Long result = prac.calcNFactorialRecursive(factorialN);
            if (result != 120)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        System.out.println("\nTesting Fibonacci Methods");
        System.out.println("=========================");

        // TEST 3: Iterative Fibonacci
        try {
            iNumTests++;
            System.out.print("Iterative Fibonacci of " + fibonacciN + ": ");
            int result = prac.fibInterative(fibonacciN);
            if (result != 13)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        // TEST 4: Recursive Fibonacci
        try {
            iNumTests++;
            System.out.print("Recursive Fibonacci of " + fibonacciN + ": ");
            int result = prac.fibRecursive(fibonacciN);
            if (result != 13)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        // TEST 5: Optimised Recursive Fibonacci
        try {
            iNumTests++;
            System.out.print("Optimised Recursive Fibonacci of " + fibonacciN + ": ");
            int result = prac.fibRecursiveOptimised(fibonacciN);
            if (result != 13)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        System.out.println("\nTesting GCD");
        System.out.println("============");

        // TEST 6: GCD
        try {
            iNumTests++;
            System.out.print("GCD of " + gcdA + " and " + gcdB + ": ");
            int result = Prac2.gcd(gcdA, gcdB);
            if (result != 3)
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        System.out.println("\nTesting Decimal to Base Conversion");
        System.out.println("=================================");

        // TEST 7: Decimal to Base
        try {
            iNumTests++;
            System.out.print(decimalToConvert + " to base " + baseToConvert + ": ");
            String result = Prac2.converter(decimalToConvert, baseToConvert);
            if (!result.equals("FF"))
                throw new IllegalArgumentException("Incorrect result");
            iNumPassed++;
            System.out.println("passed");
        } catch (Exception e) {
            System.out.println("FAILED");
        }

        System.out.println("\nTesting Tower of Hanoi");
        System.out.println("=====================");

        // TEST 8: Tower of Hanoi
        try {
            iNumTests++;
            System.out.print("Tower of Hanoi with " + hanoiN + " disks: ");

            Prac2.moveCount = 0; // Reset move count before testing
            int expectedMoves = (int) Math.pow(2, hanoiN) - 1; // 2^n - 1
            Prac2.towerofHanoi(hanoiN, 1, 3, 1);

            if (Prac2.moveCount == expectedMoves) {
                iNumPassed++;
                System.out.println("Passed (" + Prac2.moveCount + " moves)");
            } else {
                System.out.println("FAILED - Expected " + expectedMoves + " moves, but got " + Prac2.moveCount);
            }
        } catch (Exception e) {
        }

        System.out.println("\nNumber PASSED: " + iNumPassed + "/" + iNumTests
                + " -> " + (iNumPassed * 100 / iNumTests) + "%");
    }
}

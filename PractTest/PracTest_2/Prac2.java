
//This file contains all the algorithms for pracTest 2
import java.util.HashMap;
import java.util.Map;

public class Prac2 {

    // Factorial Calculation using Iteration
    public long calcNFactorial(int n) {
        long nFactorial = 1;
        for (int ii = n; ii >= 2; ii--)
            nFactorial *= ii;
        return nFactorial;
    }

    // Factorial Calculation using Recursion
    public long calcNFactorialRecursive(int n) {
        if (n == 0)
            return 1;
        else
            return n * calcNFactorialRecursive(n - 1);
    }

    // Fibonacci Calculation using Iteration
    public int fibInterative(int n) {

        int fibVal = 0;
        int currVal = 1;
        int lastVal = 0;

        if (n == 0)
            fibVal = 0;
        else if (n == 1)
            fibVal = 1;
        else {
            for (int ii = 2; ii <= n; ii++) {
                fibVal = currVal + lastVal;
                lastVal = currVal;
                currVal = fibVal;
            }
        }
        return fibVal;
    }

    // Fibonacci Calculation using Recursion
    public int fibRecursive(int n) {

        int fibVal = 0;

        if (n == 0)
            fibVal = 0;
        else if (n == 1)
            fibVal = 1;
        else {
            fibVal = fibRecursive(n - 1) + fibRecursive(n - 2);
        }
        return fibVal;
    }

    // Optimised Recursive Fibonacci Calculation using Memoization
    private Map<Integer, Integer> fibMemo = new HashMap<>();

    public int fibRecursiveOptimised(int n) {

        if (n == 0)
            return 0;
        if (n == 1)
            return 1;
        if (fibMemo.containsKey(n)) {
            return fibMemo.get(n);
        }
        int fibVal = fibRecursiveOptimised(n - 1) + fibRecursiveOptimised(n - 2);
        fibMemo.put(n, fibVal);
        return fibVal;
    }

    // Greatest Common Divisor (GCD) Calculation using Recursion
    // Euclidean algorithm was used for this
    // https://www.programiz.com/java-programming/examples/gcd-hcf-recursion
    public static int gcd(int a, int b) {
        // Base case
        if (b == 0)
            return a;
        // Recursive case
        return gcd(b, a % b);
    }

    // Recursive Algorithm for converting
    // https://stackoverflow.com/questions/71536371/recursive-number-converter-in-java
    // process remainders in reverse order
    public static String converter(int decimal, int base) {
        String digits = "0123456789ABCDEF";
        if (decimal < base) {
            return String.valueOf(digits.charAt(decimal));
        } else {
            // build results as recursion unwinds
            return converter(decimal / base, base) + digits.charAt(decimal % base);
        }
    }

    public static int moveCount = 0; // static variable to count moves
    // Tower of Hanoi

    public static void towerofHanoi(int n, int src, int dest, int level) {
        if (n == 1) {
            moveDisk(n, src, dest, level);
            moveCount++;
        } else {
            int tmp = 6 - src - dest; // remaining peg
            towerofHanoi(n - 1, src, tmp, level + 1);
            moveDisk(n, src, dest, level);
            moveCount++;
            towerofHanoi(n - 1, tmp, dest, level + 1);
        }
    }

    // Method to print the move of a disk from one peg to another
    public static void moveDisk(int n, int src, int dest, int level) {
        String indent = "  ".repeat(level - 1);
        System.out.println(indent + "Recursion Level=" + level);
        System.out.println(indent + "Moving Disk " + n + " from Source " + src + " to Destination " + dest);
        System.out.println(indent + "n=" + n + ", src=" + src + ", dest=" + dest);
    }

}

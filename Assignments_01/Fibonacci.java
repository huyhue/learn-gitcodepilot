import java.util.HashMap;
import java.util.Map;

public class Fibonacci {

    // A function that calculates the nth Fibonacci number using recursion with memoization to optimize performance
    private static Map<Integer, Long> memo = new HashMap<>();

    public static long fibonacci(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n cannot be negative");
        }
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        
        // Return already calculated value from memo to optimize performance
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        
        // Calculate and store in memo
        long result = fibonacci(n - 1) + fibonacci(n - 2);
        memo.put(n, result);
        return result;
    }
    
    public static void main(String[] args) {
        /*
         * How to test the Fibonacci function:
         * 
         * Test Case 1: Base case n = 0
         * We expect the output to be 0 since the 0th Fibonacci number is 0.
         * System.out.println("Fibonacci of 0: " + fibonacci(0)); // Expected: 0
         *
         * Test Case 2: Base case n = 1
         * We expect the output to be 1 since the 1st Fibonacci number is 1.
         * System.out.println("Fibonacci of 1: " + fibonacci(1)); // Expected: 1
         *
         * Test Case 3: Recursive case n = 10
         * We expect the output to be 55. The program should quickly calculate this
         * by using stored values (memoization) and avoiding redundant calculations.
         * System.out.println("Fibonacci of 10: " + fibonacci(10)); // Expected: 55
         */
        
        // Example executions
        System.out.println("Fibonacci of 0: " + fibonacci(0));
        System.out.println("Fibonacci of 1: " + fibonacci(1));
        System.out.println("Fibonacci of 10: " + fibonacci(10));
    }
}

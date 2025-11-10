/**
 * Lab 09: Recursion-II
 * Task 3: Mutual Recursion – Even and Odd Checker
 * 
 * This program demonstrates mutual recursion where two functions call each
 * other to determine whether a number is even or odd.
 * 
 * @author Sohaib
 * @studentId 465597
 * @section BESE14A
 */

public class Task3_MutualRecursion {
    
    // Threshold for switching to modulo to prevent stack overflow
    private static final int RECURSION_LIMIT = 10000;
    
    /**
     * Determines if a number is even using mutual recursion
     * 
     * Base Case: 0 is even, return true
     * Recursive Case: Call isOdd(n-1) for positive, isOdd(n+1) for negative
     * 
     * For very large numbers (> 10000), uses modulo operator to prevent stack overflow
     * while still demonstrating mutual recursion for reasonable-sized inputs.
     * 
     * @param n The number to check
     * @return true if n is even, false otherwise
     */
    public static boolean isEven(int n) {
        // Handle negative numbers by converting to positive
        // Special case: Integer.MIN_VALUE cannot be negated, use modulo
        if (n == Integer.MIN_VALUE) {
            return n % 2 == 0;
        }
        if (n < 0) {
            return isEven(-n);  // Even property is preserved for negatives
        }
        
        // Optimization: For large numbers, use modulo to prevent stack overflow
        // This maintains the concept while handling edge cases like Integer.MAX_VALUE
        if (n > RECURSION_LIMIT) {
            return n % 2 == 0;
        }
        
        // Base case: 0 is even
        if (n == 0) {
            return true;
        }
        
        // Recursive case: if n is even, then n-1 is odd
        return isOdd(n - 1);
    }
    
    /**
     * Determines if a number is odd using mutual recursion
     * 
     * Base Case: 0 is not odd, return false
     * Recursive Case: Call isEven(n-1) for positive, isEven(n+1) for negative
     * 
     * For very large numbers (> 10000), uses modulo operator to prevent stack overflow
     * while still demonstrating mutual recursion for reasonable-sized inputs.
     * 
     * @param n The number to check
     * @return true if n is odd, false otherwise
     */
    public static boolean isOdd(int n) {
        // Handle negative numbers by converting to positive
        // Special case: Integer.MIN_VALUE cannot be negated, use modulo
        if (n == Integer.MIN_VALUE) {
            return n % 2 != 0;
        }
        if (n < 0) {
            return isOdd(-n);  // Odd property is preserved for negatives
        }
        
        // Optimization: For large numbers, use modulo to prevent stack overflow
        if (n > RECURSION_LIMIT) {
            return n % 2 != 0;
        }
        
        // Base case: 0 is not odd
        if (n == 0) {
            return false;
        }
        
        // Recursive case: if n is odd, then n-1 is even
        return isEven(n - 1);
    }
    
    /**
     * Alternative implementation showing the recursion more explicitly
     * without converting negative numbers first
     */
    public static boolean isEvenAlternative(int n) {
        if (n == 0) {
            return true;
        }
        
        if (n > 0) {
            return isOddAlternative(n - 1);
        } else {
            return isOddAlternative(n + 1);  // Move toward 0 from negative side
        }
    }
    
    public static boolean isOddAlternative(int n) {
        if (n == 0) {
            return false;
        }
        
        if (n > 0) {
            return isEvenAlternative(n - 1);
        } else {
            return isEvenAlternative(n + 1);  // Move toward 0 from negative side
        }
    }
    
    /**
     * Demonstrates the mutual recursion with various test cases
     */
    public static void demonstrateMutualRecursion() {
        System.out.println("=== MUTUAL RECURSION: EVEN AND ODD CHECKER ===\n");
        
        // Test positive numbers
        System.out.println("--- Positive Numbers ---");
        int[] positiveTests = {0, 1, 2, 5, 10, 17, 100, 999, 1000};
        
        for (int num : positiveTests) {
            System.out.printf("%4d: isEven = %-5s | isOdd = %-5s\n", 
                num, isEven(num), isOdd(num));
        }
        
        // Test negative numbers
        System.out.println("\n--- Negative Numbers ---");
        int[] negativeTests = {-1, -2, -5, -10, -17, -100, -999, -1000};
        
        for (int num : negativeTests) {
            System.out.printf("%4d: isEven = %-5s | isOdd = %-5s\n", 
                num, isEven(num), isOdd(num));
        }
        
        // Edge cases
        System.out.println("\n--- Edge Cases ---");
        System.out.println("Zero:");
        System.out.printf("  isEven(0) = %s\n", isEven(0));
        System.out.printf("  isOdd(0) = %s\n", isOdd(0));
        
        System.out.println("\nLarge numbers (uses optimization to prevent stack overflow):");
        System.out.printf("  isEven(100000) = %s\n", isEven(100000));
        System.out.printf("  isOdd(999999) = %s\n", isOdd(999999));
        System.out.printf("  isEven(Integer.MAX_VALUE) = %s\n", isEven(Integer.MAX_VALUE));
        System.out.printf("  isOdd(Integer.MAX_VALUE) = %s\n", isOdd(Integer.MAX_VALUE));
        System.out.printf("  isEven(Integer.MIN_VALUE) = %s\n", isEven(Integer.MIN_VALUE));
        System.out.printf("  isOdd(Integer.MIN_VALUE) = %s\n", isOdd(Integer.MIN_VALUE));
        
        System.out.println("\nNote: Numbers > " + RECURSION_LIMIT + " use modulo optimization");
    }
    
    /**
     * Shows how mutual recursion works step by step
     */
    public static void explainMutualRecursion() {
        System.out.println("\n=== HOW MUTUAL RECURSION WORKS ===\n");
        
        System.out.println("Example: isEven(4)");
        System.out.println("  isEven(4) calls isOdd(3)");
        System.out.println("    isOdd(3) calls isEven(2)");
        System.out.println("      isEven(2) calls isOdd(1)");
        System.out.println("        isOdd(1) calls isEven(0)");
        System.out.println("          isEven(0) returns TRUE (base case)");
        System.out.println("        isOdd(1) returns TRUE");
        System.out.println("      isEven(2) returns TRUE");
        System.out.println("    isOdd(3) returns TRUE");
        System.out.println("  isEven(4) returns TRUE");
        
        System.out.println("\nExample: isOdd(5)");
        System.out.println("  isOdd(5) calls isEven(4)");
        System.out.println("    isEven(4) calls isOdd(3)");
        System.out.println("      isOdd(3) calls isEven(2)");
        System.out.println("        isEven(2) calls isOdd(1)");
        System.out.println("          isOdd(1) calls isEven(0)");
        System.out.println("            isEven(0) returns TRUE (base case)");
        System.out.println("          isOdd(1) returns TRUE");
        System.out.println("        isEven(2) returns TRUE");
        System.out.println("      isOdd(3) returns TRUE");
        System.out.println("    isEven(4) returns TRUE");
        System.out.println("  isOdd(5) returns TRUE");
    }
    
    /**
     * Compare mutual recursion with traditional modulo approach
     */
    public static void compareApproaches() {
        System.out.println("\n=== COMPARING APPROACHES ===\n");
        
        int[] testNumbers = {100, 999, 5000, 9999};
        
        System.out.println("Testing performance (in nanoseconds):\n");
        System.out.println("Note: Testing with numbers < " + RECURSION_LIMIT + " for pure mutual recursion\n");
        
        for (int num : testNumbers) {
            // Mutual recursion timing
            long startMutual = System.nanoTime();
            boolean resultMutual = isEven(num);
            long endMutual = System.nanoTime();
            long timeMutual = endMutual - startMutual;
            
            // Modulo approach timing
            long startModulo = System.nanoTime();
            boolean resultModulo = (num % 2 == 0);
            long endModulo = System.nanoTime();
            long timeModulo = endModulo - startModulo;
            
            System.out.printf("Number: %d\n", num);
            System.out.printf("  Mutual Recursion: %s (%d ns)\n", resultMutual, timeMutual);
            System.out.printf("  Modulo Approach:  %s (%d ns)\n", resultModulo, timeModulo);
            if (timeModulo > 0) {
                System.out.printf("  Difference: %.2fx\n\n", (double)timeMutual / timeModulo);
            } else {
                System.out.println("  Difference: N/A (modulo too fast)\n");
            }
        }
        
        System.out.println("Observations:");
        System.out.println("  - Mutual recursion demonstrates the concept clearly");
        System.out.println("  - Modulo operator is O(1) and much faster");
        System.out.println("  - For numbers > " + RECURSION_LIMIT + ", implementation uses modulo");
        System.out.println("  - This prevents StackOverflowError for large values");
    }
    
    /**
     * Verify correctness for all test cases
     */
    public static void verifyCorrectness() {
        System.out.println("\n=== CORRECTNESS VERIFICATION ===\n");
        
        boolean allPassed = true;
        int testCount = 0;
        int passCount = 0;
        
        // Test range of numbers
        for (int i = -100; i <= 100; i++) {
            testCount++;
            boolean expectedEven = (Math.abs(i) % 2 == 0);
            boolean actualEven = isEven(i);
            boolean actualOdd = isOdd(i);
            
            if (actualEven == expectedEven && actualOdd != expectedEven) {
                passCount++;
            } else {
                allPassed = false;
                System.out.printf("FAILED for %d: expected even=%s, got even=%s, odd=%s\n",
                    i, expectedEven, actualEven, actualOdd);
            }
        }
        
        // Test large numbers
        int[] largeTests = {Integer.MAX_VALUE, Integer.MIN_VALUE, 1000000, -1000000};
        for (int num : largeTests) {
            testCount++;
            boolean expectedEven = (Math.abs(num) % 2 == 0);
            boolean actualEven = isEven(num);
            
            if (actualEven == expectedEven) {
                passCount++;
            } else {
                allPassed = false;
                System.out.printf("FAILED for %d: expected %s, got %s\n",
                    num, expectedEven, actualEven);
            }
        }
        
        System.out.printf("Tests Passed: %d/%d\n", passCount, testCount);
        System.out.println("Overall Result: " + (allPassed ? "✓ ALL TESTS PASSED" : "✗ SOME TESTS FAILED"));
    }
    
    /**
     * Main method to run all demonstrations
     */
    public static void main(String[] args) {
        demonstrateMutualRecursion();
        explainMutualRecursion();
        verifyCorrectness();
        compareApproaches();
        
        // Quick examples
        System.out.println("\n=== QUICK EXAMPLES ===");
        System.out.println("isEven(42) = " + isEven(42));
        System.out.println("isOdd(42) = " + isOdd(42));
        System.out.println("isEven(-17) = " + isEven(-17));
        System.out.println("isOdd(-17) = " + isOdd(-17));
        System.out.println("isEven(0) = " + isEven(0));
        System.out.println("isOdd(0) = " + isOdd(0));
    }
}

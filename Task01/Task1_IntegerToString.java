/**
 * Lab 09: Recursion-II
 * Task 1: Integer-to-String Conversion using Recursion
 * 
 * This program demonstrates recursive conversion of integers to string
 * representation in different bases (2-36).
 * 
 * @author Sohaib
 * @studentId 465597
 * @section BESE14A
 */

public class Task1_IntegerToString {
    
    // Digits for bases up to 36 (0-9, A-Z)
    private static final String DIGITS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    
    /**
     * Main recursive method to convert integer to string in given base
     * 
     * @param n The integer to convert
     * @param base The base for conversion (2-36)
     * @return String representation of n in the specified base
     * @throws IllegalArgumentException if base is invalid
     */
    public static String stringValue(int n, int base) {
        // Input validation
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base must be between 2 and 36");
        }
        
        // Handle negative numbers
        if (n < 0) {
            return "-" + stringValue(-n, base);
        }
        
        // Base case: when n is less than base
        if (n < base) {
            return String.valueOf(DIGITS.charAt(n));
        }
        
        // Recursive case: process higher digits
        return stringValue(n / base, base) + DIGITS.charAt(n % base);
    }
    
    /**
     * Helper method version using StringBuilder for efficiency
     * This is an alternative implementation that builds the string more efficiently
     * 
     * @param n The integer to convert
     * @param base The base for conversion (2-36)
     * @return String representation of n in the specified base
     */
    public static String stringValueWithHelper(int n, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base must be between 2 and 36");
        }
        
        if (n < 0) {
            return "-" + stringValueWithHelper(-n, base);
        }
        
        StringBuilder result = new StringBuilder();
        stringValueHelper(n, base, result);
        return result.toString();
    }
    
    /**
     * Helper method that uses StringBuilder to build result
     * 
     * @param n The current number to process
     * @param base The base for conversion
     * @param result StringBuilder to accumulate the result
     */
    private static void stringValueHelper(int n, int base, StringBuilder result) {
        if (n < base) {
            result.append(DIGITS.charAt(n));
            return;
        }
        
        // Process higher digits first
        stringValueHelper(n / base, base, result);
        // Then append current digit
        result.append(DIGITS.charAt(n % base));
    }
    
    /**
     * Iterative version for performance comparison
     * 
     * @param n The integer to convert
     * @param base The base for conversion (2-36)
     * @return String representation of n in the specified base
     */
    public static String stringValueIterative(int n, int base) {
        if (base < 2 || base > 36) {
            throw new IllegalArgumentException("Base must be between 2 and 36");
        }
        
        if (n == 0) {
            return "0";
        }
        
        boolean negative = n < 0;
        n = Math.abs(n);
        
        StringBuilder result = new StringBuilder();
        
        while (n > 0) {
            result.insert(0, DIGITS.charAt(n % base));
            n /= base;
        }
        
        if (negative) {
            result.insert(0, '-');
        }
        
        return result.toString();
    }
    
    /**
     * Performance comparison between recursive and iterative approaches
     */
    public static void comparePerformance() {
        int[] testNumbers = {12345, 999999, 16777216, -54321};
        int[] testBases = {2, 8, 10, 16, 36};
        
        System.out.println("=== PERFORMANCE COMPARISON ===\n");
        
        for (int num : testNumbers) {
            for (int base : testBases) {
                // Recursive version timing
                long startRecursive = System.nanoTime();
                String resultRecursive = stringValue(num, base);
                long endRecursive = System.nanoTime();
                long timeRecursive = endRecursive - startRecursive;
                
                // Iterative version timing
                long startIterative = System.nanoTime();
                String resultIterative = stringValueIterative(num, base);
                long endIterative = System.nanoTime();
                long timeIterative = endIterative - startIterative;
                
                System.out.printf("Number: %d, Base: %d\n", num, base);
                System.out.printf("  Recursive: %s (Time: %d ns)\n", resultRecursive, timeRecursive);
                System.out.printf("  Iterative: %s (Time: %d ns)\n", resultIterative, timeIterative);
                System.out.printf("  Difference: %.2f%%\n\n", 
                    ((double)(timeRecursive - timeIterative) / timeIterative * 100));
            }
        }
    }
    
    /**
     * Demonstration of the conversion methods
     */
    public static void demonstrateConversions() {
        System.out.println("\n\n=== INTEGER TO STRING CONVERSION DEMO ===\n");
        
        // Test different bases
        int[] numbers = {42, 255, 1000, -456, 12345};
        int[] bases = {2, 8, 10, 16, 36};
        
        for (int num : numbers) {
            System.out.println("Converting " + num + ":");
            for (int base : bases) {
                String result = stringValue(num, base);
                System.out.printf("  Base %2d: %s\n", base, result);
            }
            System.out.println();
        }
        
        // Special test cases
        System.out.println("=== SPECIAL CASES ===\n");
        System.out.println("Zero in different bases:");
        for (int base = 2; base <= 16; base += 2) {
            System.out.printf("  Base %2d: %s\n", base, stringValue(0, base));
        }
        
        System.out.println("\nMaximum integer values:");
        System.out.println("  Binary: " + stringValue(Integer.MAX_VALUE, 2));
        System.out.println("  Hex: " + stringValue(Integer.MAX_VALUE, 16));
        System.out.println("  Base 36: " + stringValue(Integer.MAX_VALUE, 36));
        
        // Test helper method version
        System.out.println("\n=== TESTING HELPER METHOD VERSION ===\n");
        System.out.println("1024 in base 2: " + stringValueWithHelper(1024, 2));
        System.out.println("1024 in base 16: " + stringValueWithHelper(1024, 16));
        System.out.println("-777 in base 8: " + stringValueWithHelper(-777, 8));
    }
    
    /**
     * Test input validation
     */
    public static void testValidation() {
        System.out.println("\n=== INPUT VALIDATION TESTS ===\n");
        
        // Test invalid bases
        int[] invalidBases = {1, 0, -5, 37, 100};
        
        for (int base : invalidBases) {
            try {
                String result = stringValue(123, base);
                System.out.println("ERROR: Should have thrown exception for base " + base);
            } catch (IllegalArgumentException e) {
                System.out.println("✓ Correctly rejected base " + base + ": " + e.getMessage());
            }
        }
    }
    
    /**
     * Main method to run all demonstrations
     */
    public static void main(String[] args) {
        demonstrateConversions();
        testValidation();
        comparePerformance();
        
        // Interactive example
        System.out.println("\n=== QUICK EXAMPLES ===");
        System.out.println("42 in binary: " + stringValue(42, 2));
        System.out.println("255 in hex: " + stringValue(255, 16));
        System.out.println("1000 in octal: " + stringValue(1000, 8));
        System.out.println("12345 in base 36: " + stringValue(12345, 36));
        System.out.println("-999 in decimal: " + stringValue(-999, 10));
    }
}

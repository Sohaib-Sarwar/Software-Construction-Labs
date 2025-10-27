import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * StringPermutations - A program that generates all permutations of a given string.
 * 
 * Specifications:
 * - Generates all permutations of a string using recursive and iterative algorithms
 * - Supports options to include or exclude duplicate permutations
 * - Provides performance comparison between recursive and iterative approaches
 * 
 * Time Complexity Analysis:
 * - Recursive: O(n! * n) where n is the length of the string
 *   - n! permutations, each taking O(n) time to create
 * - Iterative: O(n! * n) - same complexity but different constant factors
 * - Space Complexity: O(n! * n) to store all permutations
 * 
 * @author Lab 08 - Software Construction
 * @version 1.0
 */
public class StringPermutations {
    
    private boolean includeDuplicates;
    
    /**
     * Constructor
     * 
     * @param includeDuplicates if true, includes duplicate permutations; otherwise excludes them
     */
    public StringPermutations(boolean includeDuplicates) {
        this.includeDuplicates = includeDuplicates;
    }
    
    /**
     * Generates all permutations of a string using a recursive algorithm.
     * 
     * Specification:
     * - Requires: input string is not null
     * - Effects: Generates all permutations using backtracking recursion
     * - Returns: List of all permutations (unique if includeDuplicates is false)
     * - Throws: IllegalArgumentException if input is null
     * 
     * Time Complexity: O(n! * n) where n is the length of the string
     * Space Complexity: O(n! * n) for storing results + O(n) for recursion stack
     * 
     * @param str the input string
     * @return list of all permutations
     */
    public List<String> generatePermutationsRecursive(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> result = new ArrayList<>();
        
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        if (includeDuplicates) {
            generatePermutationsRecursiveHelper(str.toCharArray(), 0, result);
        } else {
            Set<String> uniquePerms = new HashSet<>();
            generatePermutationsRecursiveHelper(str.toCharArray(), 0, result);
            // Remove duplicates by converting to set and back
            uniquePerms.addAll(result);
            result.clear();
            result.addAll(uniquePerms);
        }
        
        return result;
    }
    
    /**
     * Recursive helper method using backtracking approach.
     * 
     * Base Case: When index reaches the end of the array, we have a complete permutation
     * Recursive Step: For each position, try all possible characters by swapping
     * 
     * Algorithm:
     * 1. If we've processed all positions (index == chars.length), add the permutation
     * 2. For each position from index to end:
     *    a. Swap current position with index
     *    b. Recursively generate permutations for remaining positions
     *    c. Backtrack by swapping back
     * 
     * @param chars character array being permuted
     * @param index current position being fixed
     * @param result list to store permutations
     */
    private void generatePermutationsRecursiveHelper(char[] chars, int index, List<String> result) {
        // Base case: we've fixed all positions
        if (index == chars.length) {
            result.add(new String(chars));
            return;
        }
        
        // Recursive step: try each character at the current position
        for (int i = index; i < chars.length; i++) {
            // Swap to fix character at current position
            swap(chars, index, i);
            
            // Recursively generate permutations for remaining positions
            generatePermutationsRecursiveHelper(chars, index + 1, result);
            
            // Backtrack: restore original order
            swap(chars, index, i);
        }
    }
    
    /**
     * Generates all permutations of a string using an iterative algorithm.
     * 
     * Specification:
     * - Requires: input string is not null
     * - Effects: Generates all permutations using Heap's algorithm (iterative)
     * - Returns: List of all permutations (unique if includeDuplicates is false)
     * 
     * Time Complexity: O(n! * n)
     * Space Complexity: O(n! * n) for storing results + O(n) for auxiliary array
     * 
     * This implementation uses Heap's algorithm which generates permutations
     * by generating all possible swaps. For large strings, it has similar
     * performance to the recursive solution but avoids recursion overhead.
     * 
     * @param str the input string
     * @return list of all permutations
     */
    public List<String> generatePermutationsIterative(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        List<String> result = new ArrayList<>();
        
        if (str.isEmpty()) {
            result.add("");
            return result;
        }
        
        char[] chars = str.toCharArray();
        int n = chars.length;
        
        // Heap's algorithm using iterative approach
        int[] c = new int[n];
        
        result.add(new String(chars));
        
        int i = 0;
        while (i < n) {
            if (c[i] < i) {
                if (i % 2 == 0) {
                    swap(chars, 0, i);
                } else {
                    swap(chars, c[i], i);
                }
                
                result.add(new String(chars));
                c[i]++;
                i = 0;
            } else {
                c[i] = 0;
                i++;
            }
        }
        
        if (!includeDuplicates) {
            // Remove duplicates
            Set<String> uniquePerms = new HashSet<>(result);
            result.clear();
            result.addAll(uniquePerms);
        }
        
        return result;
    }
    
    /**
     * Helper method to swap two elements in a character array.
     * 
     * @param chars the character array
     * @param i first index
     * @param j second index
     */
    private void swap(char[] chars, int i, int j) {
        char temp = chars[i];
        chars[i] = chars[j];
        chars[j] = temp;
    }
    
    /**
     * Compares performance of recursive vs iterative permutation generation.
     * 
     * @param str the input string to test
     * @return performance comparison results as a formatted string
     */
    public String comparePerformance(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        
        StringBuilder report = new StringBuilder();
        report.append("Performance Comparison for string: \"").append(str).append("\"\n");
        report.append("String length: ").append(str.length()).append("\n");
        report.append("Expected permutations: ");
        
        long expectedPerms = factorial(str.length());
        report.append(expectedPerms).append("\n\n");
        
        // Test recursive approach
        long startTime = System.nanoTime();
        List<String> recursiveResult = generatePermutationsRecursive(str);
        long recursiveTime = System.nanoTime() - startTime;
        
        report.append("Recursive Approach:\n");
        report.append("  Time: ").append(recursiveTime / 1_000_000.0).append(" ms\n");
        report.append("  Permutations generated: ").append(recursiveResult.size()).append("\n\n");
        
        // Test iterative approach
        startTime = System.nanoTime();
        List<String> iterativeResult = generatePermutationsIterative(str);
        long iterativeTime = System.nanoTime() - startTime;
        
        report.append("Iterative Approach:\n");
        report.append("  Time: ").append(iterativeTime / 1_000_000.0).append(" ms\n");
        report.append("  Permutations generated: ").append(iterativeResult.size()).append("\n\n");
        
        // Comparison
        double speedup = (double) recursiveTime / iterativeTime;
        report.append("Performance Ratio (Recursive/Iterative): ").append(String.format("%.2f", speedup)).append("\n");
        
        if (speedup > 1.1) {
            report.append("Iterative is faster\n");
        } else if (speedup < 0.9) {
            report.append("Recursive is faster\n");
        } else {
            report.append("Similar performance\n");
        }
        
        return report.toString();
    }
    
    /**
     * Calculates factorial of n.
     * 
     * @param n the number
     * @return n!
     */
    private long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    /**
     * Main method for command-line interface.
     * 
     * Usage: java StringPermutations <string> [-d] [-i] [-c]
     * Options:
     *   -d : Include duplicate permutations (default is to exclude duplicates)
     *   -i : Use iterative algorithm (default is recursive)
     *   -c : Compare performance of both algorithms
     * 
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java StringPermutations <string> [-d] [-i] [-c]");
            System.out.println("Options:");
            System.out.println("  -d : Include duplicate permutations");
            System.out.println("  -i : Use iterative algorithm");
            System.out.println("  -c : Compare performance");
            return;
        }
        
        String inputStr = args[0];
        boolean includeDuplicates = false;
        boolean useIterative = false;
        boolean comparePerformance = false;
        
        // Parse options
        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "-d":
                    includeDuplicates = true;
                    break;
                case "-i":
                    useIterative = true;
                    break;
                case "-c":
                    comparePerformance = true;
                    break;
            }
        }
        
        try {
            StringPermutations permGenerator = new StringPermutations(includeDuplicates);
            
            System.out.println("Input string: \"" + inputStr + "\"");
            System.out.println("Include duplicates: " + includeDuplicates);
            System.out.println("----------------------------------------");
            
            if (comparePerformance) {
                // Performance comparison mode
                String comparison = permGenerator.comparePerformance(inputStr);
                System.out.println(comparison);
            } else {
                // Normal permutation generation
                List<String> permutations;
                String algorithm;
                
                if (useIterative) {
                    algorithm = "Iterative";
                    permutations = permGenerator.generatePermutationsIterative(inputStr);
                } else {
                    algorithm = "Recursive";
                    permutations = permGenerator.generatePermutationsRecursive(inputStr);
                }
                
                System.out.println("Algorithm: " + algorithm);
                System.out.println("Total permutations: " + permutations.size());
                System.out.println("\nPermutations:");
                
                for (int i = 0; i < permutations.size(); i++) {
                    System.out.println((i + 1) + ". " + permutations.get(i));
                }
            }
            
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

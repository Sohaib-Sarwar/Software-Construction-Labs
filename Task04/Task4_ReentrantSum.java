/**
 * Lab 09: Recursion-II
 * Task 4: Reentrant Recursive Sum
 * 
 * This program demonstrates reentrant recursive functions that can be safely
 * used in multi-threaded environments. It shows the difference between
 * reentrant-safe and non-reentrant implementations.
 * 
 * @author Sohaib
 * @studentId 465597
 * @section BESE14A
 */

import java.util.Arrays;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class Task4_ReentrantSum {
    
    // ==================== REENTRANT-SAFE IMPLEMENTATION ====================
    
    /**
     * REENTRANT-SAFE: Recursive method to sum array elements
     * Uses only local variables and parameters (no static or shared mutable data)
     * 
     * @param arr The array to sum
     * @param index Current index being processed
     * @return Sum of elements from index to end of array
     */
    public static int sumArray(int[] arr, int index) {
        // Base case: reached end of array
        if (index >= arr.length) {
            return 0;
        }
        
        // Recursive case: current element + sum of rest
        return arr[index] + sumArray(arr, index + 1);
    }
    
    /**
     * Convenience method that starts from index 0
     * 
     * @param arr The array to sum
     * @return Sum of all elements
     */
    public static int sumArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        return sumArray(arr, 0);
    }
    
    // ==================== NON-REENTRANT IMPLEMENTATION ====================
    
    // Shared mutable state (BAD for thread safety!)
    private static int sharedSum = 0;
    private static int sharedIndex = 0;
    
    /**
     * NON-REENTRANT: Recursive method using shared mutable state
     * This is NOT thread-safe and will produce incorrect results in concurrent use
     * 
     * @param arr The array to sum
     * @return Sum of all elements (unreliable in multi-threaded context)
     */
    public static int sumArrayNonReentrant(int[] arr) {
        if (sharedIndex >= arr.length) {
            return sharedSum;
        }
        
        // Modifying shared state (NOT reentrant!)
        sharedSum += arr[sharedIndex];
        sharedIndex++;
        
        return sumArrayNonReentrant(arr);
    }
    
    /**
     * Reset shared state (needed for non-reentrant version)
     */
    private static void resetSharedState() {
        sharedSum = 0;
        sharedIndex = 0;
    }
    
    // ==================== SYNCHRONIZED NON-REENTRANT ====================
    
    private static int synchronizedSum = 0;
    private static int synchronizedIndex = 0;
    private static final Object lock = new Object();
    
    /**
     * SYNCHRONIZED NON-REENTRANT: Uses synchronization to protect shared state
     * Thread-safe but less efficient due to blocking
     * 
     * @param arr The array to sum
     * @return Sum of all elements
     */
    public static int sumArraySynchronized(int[] arr) {
        synchronized (lock) {
            if (synchronizedIndex >= arr.length) {
                return synchronizedSum;
            }
            
            synchronizedSum += arr[synchronizedIndex];
            synchronizedIndex++;
            
            return sumArraySynchronized(arr);
        }
    }
    
    /**
     * Reset synchronized state
     */
    private static void resetSynchronizedState() {
        synchronized (lock) {
            synchronizedSum = 0;
            synchronizedIndex = 0;
        }
    }
    
    // ==================== DEMONSTRATION AND TESTING ====================
    
    /**
     * Demonstrate reentrant-safe implementation with concurrent threads
     */
    public static void demonstrateReentrantSafe() throws InterruptedException {
        System.out.println("=== REENTRANT-SAFE IMPLEMENTATION ===\n");
        
        final int NUM_THREADS = 10;
        final int ARRAY_SIZE = 1000;
        
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        CountDownLatch latch = new CountDownLatch(NUM_THREADS);
        
        // Create test array
        int[] testArray = new int[ARRAY_SIZE];
        for (int i = 0; i < ARRAY_SIZE; i++) {
            testArray[i] = i + 1;
        }
        
        // Calculate expected sum
        int expectedSum = ARRAY_SIZE * (ARRAY_SIZE + 1) / 2;
        System.out.println("Expected sum: " + expectedSum);
        System.out.println("Array size: " + ARRAY_SIZE);
        System.out.println("Number of threads: " + NUM_THREADS);
        System.out.println("\nStarting concurrent calculations...\n");
        
        // Store results from each thread
        final int[] results = new int[NUM_THREADS];
        
        // Launch concurrent threads
        for (int i = 0; i < NUM_THREADS; i++) {
            final int threadId = i;
            executor.submit(() -> {
                try {
                    // Each thread independently calculates sum
                    int result = sumArray(testArray);
                    results[threadId] = result;
                    
                    System.out.printf("Thread %2d completed: sum = %d %s\n", 
                        threadId, result, 
                        (result == expectedSum) ? "✓" : "✗ ERROR");
                    
                } finally {
                    latch.countDown();
                }
            });
        }
        
        // Wait for all threads to complete
        latch.await();
        executor.shutdown();
        
        // Verify all results are correct
        System.out.println("\n--- Results Verification ---");
        boolean allCorrect = true;
        for (int i = 0; i < NUM_THREADS; i++) {
            if (results[i] != expectedSum) {
                allCorrect = false;
                System.out.printf("Thread %d: INCORRECT (got %d, expected %d)\n", 
                    i, results[i], expectedSum);
            }
        }
        
        if (allCorrect) {
            System.out.println("✓ ALL THREADS PRODUCED CORRECT RESULTS!");
            System.out.println("  This demonstrates REENTRANCY: the function can be");
            System.out.println("  safely called concurrently by multiple threads.");
        } else {
            System.out.println("✗ Some threads produced incorrect results!");
        }
    }
    
    /**
     * Demonstrate NON-reentrant implementation (will fail with concurrent threads)
     */
    public static void demonstrateNonReentrant() throws InterruptedException {
        System.out.println("\n\n=== NON-REENTRANT IMPLEMENTATION ===\n");
        
        final int NUM_THREADS = 5;
        final int ARRAY_SIZE = 100;
        
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        CountDownLatch latch = new CountDownLatch(NUM_THREADS);
        
        // Create test array
        int[] testArray = new int[ARRAY_SIZE];
        for (int i = 0; i < ARRAY_SIZE; i++) {
            testArray[i] = i + 1;
        }
        
        int expectedSum = ARRAY_SIZE * (ARRAY_SIZE + 1) / 2;
        System.out.println("Expected sum: " + expectedSum);
        System.out.println("Array size: " + ARRAY_SIZE);
        System.out.println("Number of threads: " + NUM_THREADS);
        System.out.println("\nStarting concurrent calculations...");
        System.out.println("WARNING: This will likely produce INCORRECT results!\n");
        
        final int[] results = new int[NUM_THREADS];
        
        // Launch concurrent threads
        for (int i = 0; i < NUM_THREADS; i++) {
            final int threadId = i;
            executor.submit(() -> {
                try {
                    // Reset state before each call (still not thread-safe!)
                    resetSharedState();
                    
                    // Each thread tries to calculate sum (will interfere with others)
                    int result = sumArrayNonReentrant(testArray);
                    results[threadId] = result;
                    
                    System.out.printf("Thread %2d completed: sum = %d %s\n", 
                        threadId, result, 
                        (result == expectedSum) ? "✓" : "✗ ERROR");
                    
                } finally {
                    latch.countDown();
                }
            });
        }
        
        latch.await();
        executor.shutdown();
        
        // Verify results
        System.out.println("\n--- Results Verification ---");
        int correctCount = 0;
        for (int i = 0; i < NUM_THREADS; i++) {
            if (results[i] == expectedSum) {
                correctCount++;
            }
        }
        
        System.out.printf("Correct results: %d/%d\n", correctCount, NUM_THREADS);
        
        if (correctCount < NUM_THREADS) {
            System.out.println("✗ NON-REENTRANT code produced INCORRECT results!");
            System.out.println("  This is because shared mutable state causes");
            System.out.println("  race conditions when accessed concurrently.");
        } else {
            System.out.println("Note: By chance, all results were correct this time,");
            System.out.println("      but this is NOT guaranteed with non-reentrant code!");
        }
    }
    
    /**
     * Demonstrate synchronized non-reentrant implementation
     */
    public static void demonstrateSynchronized() throws InterruptedException {
        System.out.println("\n\n=== SYNCHRONIZED NON-REENTRANT IMPLEMENTATION ===\n");
        
        final int NUM_THREADS = 5;
        final int ARRAY_SIZE = 100;
        
        // Create test array
        int[] testArray = new int[ARRAY_SIZE];
        for (int i = 0; i < ARRAY_SIZE; i++) {
            testArray[i] = i + 1;
        }
        
        int expectedSum = ARRAY_SIZE * (ARRAY_SIZE + 1) / 2;
        System.out.println("Expected sum: " + expectedSum);
        System.out.println("Array size: " + ARRAY_SIZE);
        System.out.println("Number of threads: " + NUM_THREADS);
        System.out.println("\nStarting concurrent calculations with synchronization...\n");
        
        final int[] results = new int[NUM_THREADS];
        
        // Sequential execution due to synchronization
        for (int i = 0; i < NUM_THREADS; i++) {
            resetSynchronizedState();
            results[i] = sumArraySynchronized(testArray);
            System.out.printf("Thread %2d completed: sum = %d %s\n", 
                i, results[i], 
                (results[i] == expectedSum) ? "✓" : "✗ ERROR");
        }
        
        System.out.println("\n--- Results Verification ---");
        boolean allCorrect = true;
        for (int i = 0; i < NUM_THREADS; i++) {
            if (results[i] != expectedSum) {
                allCorrect = false;
            }
        }
        
        if (allCorrect) {
            System.out.println("✓ SYNCHRONIZED code produced correct results!");
            System.out.println("  However, synchronization forces sequential execution,");
            System.out.println("  making it less efficient than true reentrant code.");
        }
    }
    
    /**
     * Performance comparison between reentrant and synchronized approaches
     */
    public static void comparePerformance() throws InterruptedException {
        System.out.println("\n\n=== PERFORMANCE COMPARISON ===\n");
        
        final int NUM_ITERATIONS = 1000;
        final int ARRAY_SIZE = 500;
        
        int[] testArray = new int[ARRAY_SIZE];
        for (int i = 0; i < ARRAY_SIZE; i++) {
            testArray[i] = i + 1;
        }
        
        // Test reentrant version
        long startReentrant = System.currentTimeMillis();
        for (int i = 0; i < NUM_ITERATIONS; i++) {
            sumArray(testArray);
        }
        long endReentrant = System.currentTimeMillis();
        long timeReentrant = endReentrant - startReentrant;
        
        // Test synchronized version
        long startSync = System.currentTimeMillis();
        for (int i = 0; i < NUM_ITERATIONS; i++) {
            resetSynchronizedState();
            sumArraySynchronized(testArray);
        }
        long endSync = System.currentTimeMillis();
        long timeSync = endSync - startSync;
        
        System.out.printf("Iterations: %d\n", NUM_ITERATIONS);
        System.out.printf("Array size: %d\n\n", ARRAY_SIZE);
        
        System.out.printf("Reentrant (parallel-safe):  %d ms\n", timeReentrant);
        System.out.printf("Synchronized (sequential):  %d ms\n", timeSync);
        System.out.printf("Performance difference:     %.2fx\n", 
            (double)timeSync / timeReentrant);
        
        System.out.println("\nConclusion: Reentrant code is more efficient because");
        System.out.println("it allows true parallel execution without blocking.");
    }
    
    /**
     * Explain reentrancy concept
     */
    public static void explainReentrancy() {
        System.out.println("\n\n=== UNDERSTANDING REENTRANCY ===\n");
        
        System.out.println("REENTRANT FUNCTION:");
        System.out.println("  ✓ Uses only local variables and parameters");
        System.out.println("  ✓ No shared mutable state");
        System.out.println("  ✓ Can be safely called by multiple threads simultaneously");
        System.out.println("  ✓ Each call has its own independent execution context");
        System.out.println("  ✓ More efficient in multi-threaded environments");
        
        System.out.println("\nNON-REENTRANT FUNCTION:");
        System.out.println("  ✗ Uses shared/static mutable variables");
        System.out.println("  ✗ Can cause race conditions");
        System.out.println("  ✗ Produces incorrect results with concurrent calls");
        System.out.println("  ✗ Requires synchronization (which reduces performance)");
        
        System.out.println("\nKEY PRINCIPLE:");
        System.out.println("  A function is reentrant if it can be interrupted");
        System.out.println("  and safely called again before the previous call completes.");
    }
    
    /**
     * Main method to run all demonstrations
     */
    public static void main(String[] args) {
        try {
            explainReentrancy();
            demonstrateReentrantSafe();
            demonstrateNonReentrant();
            demonstrateSynchronized();
            comparePerformance();
            
            // Quick examples
            System.out.println("\n\n=== QUICK EXAMPLES ===");
            int[] arr1 = {1, 2, 3, 4, 5};
            System.out.println("Array: " + Arrays.toString(arr1));
            System.out.println("Sum (reentrant): " + sumArray(arr1));
            
            int[] arr2 = {10, 20, 30, 40, 50};
            System.out.println("\nArray: " + Arrays.toString(arr2));
            System.out.println("Sum (reentrant): " + sumArray(arr2));
            
        } catch (InterruptedException e) {
            System.err.println("Thread interrupted: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

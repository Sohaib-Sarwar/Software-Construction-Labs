/**
 * Lab 09: Recursion-II
 * Task 3: JUnit Test Cases for Mutual Recursion
 * 
 * Comprehensive JUnit test cases to verify correctness of isEven and isOdd
 * methods for edge cases and various scenarios.
 * 
 * @author Sohaib
 * @studentId 465597
 * @section BESE14A
 */

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

public class Task3_MutualRecursionTest {
    
    @Before
    public void setUp() {
        System.out.println("Running test...");
    }
    
    @After
    public void tearDown() {
        System.out.println("Test completed.\n");
    }
    
    /**
     * Test zero (edge case)
     */
    @Test
    public void testZero() {
        System.out.println("Testing zero:");
        assertTrue("0 should be even", Task3_MutualRecursion.isEven(0));
        assertFalse("0 should not be odd", Task3_MutualRecursion.isOdd(0));
    }
    
    /**
     * Test positive even numbers
     */
    @Test
    public void testPositiveEvenNumbers() {
        System.out.println("Testing positive even numbers:");
        int[] evenNumbers = {2, 4, 6, 10, 100, 1000, 9998};
        
        for (int num : evenNumbers) {
            assertTrue(num + " should be even", Task3_MutualRecursion.isEven(num));
            assertFalse(num + " should not be odd", Task3_MutualRecursion.isOdd(num));
        }
    }
    
    /**
     * Test positive odd numbers
     */
    @Test
    public void testPositiveOddNumbers() {
        System.out.println("Testing positive odd numbers:");
        int[] oddNumbers = {1, 3, 5, 11, 101, 1001, 9999};
        
        for (int num : oddNumbers) {
            assertFalse(num + " should not be even", Task3_MutualRecursion.isEven(num));
            assertTrue(num + " should be odd", Task3_MutualRecursion.isOdd(num));
        }
    }
    
    /**
     * Test negative even numbers
     */
    @Test
    public void testNegativeEvenNumbers() {
        System.out.println("Testing negative even numbers:");
        int[] evenNumbers = {-2, -4, -6, -10, -100, -1000, -9998};
        
        for (int num : evenNumbers) {
            assertTrue(num + " should be even", Task3_MutualRecursion.isEven(num));
            assertFalse(num + " should not be odd", Task3_MutualRecursion.isOdd(num));
        }
    }
    
    /**
     * Test negative odd numbers
     */
    @Test
    public void testNegativeOddNumbers() {
        System.out.println("Testing negative odd numbers:");
        int[] oddNumbers = {-1, -3, -5, -11, -101, -1001, -9999};
        
        for (int num : oddNumbers) {
            assertFalse(num + " should not be even", Task3_MutualRecursion.isEven(num));
            assertTrue(num + " should be odd", Task3_MutualRecursion.isOdd(num));
        }
    }
    
    /**
     * Test edge case: n = -1
     */
    @Test
    public void testNegativeOne() {
        System.out.println("Testing -1:");
        assertFalse("-1 should not be even", Task3_MutualRecursion.isEven(-1));
        assertTrue("-1 should be odd", Task3_MutualRecursion.isOdd(-1));
    }
    
    /**
     * Test edge case: n = 1
     */
    @Test
    public void testPositiveOne() {
        System.out.println("Testing 1:");
        assertFalse("1 should not be even", Task3_MutualRecursion.isEven(1));
        assertTrue("1 should be odd", Task3_MutualRecursion.isOdd(1));
    }
    
    /**
     * Test edge case: Integer.MAX_VALUE
     */
    @Test
    public void testMaxValue() {
        System.out.println("Testing Integer.MAX_VALUE:");
        int maxValue = Integer.MAX_VALUE;
        
        // Integer.MAX_VALUE = 2147483647 (odd)
        assertFalse("MAX_VALUE should not be even", Task3_MutualRecursion.isEven(maxValue));
        assertTrue("MAX_VALUE should be odd", Task3_MutualRecursion.isOdd(maxValue));
    }
    
    /**
     * Test edge case: Integer.MIN_VALUE
     */
    @Test
    public void testMinValue() {
        System.out.println("Testing Integer.MIN_VALUE:");
        int minValue = Integer.MIN_VALUE;
        
        // Integer.MIN_VALUE = -2147483648 (even)
        // Note: Math.abs(MIN_VALUE) may cause overflow, but our implementation handles it
        assertTrue("MIN_VALUE should be even", Task3_MutualRecursion.isEven(minValue));
        assertFalse("MIN_VALUE should not be odd", Task3_MutualRecursion.isOdd(minValue));
    }
    
    /**
     * Test consistency: isEven and isOdd should be opposite
     */
    @Test
    public void testConsistency() {
        System.out.println("Testing consistency (isEven and isOdd should be opposite):");
        
        for (int i = -100; i <= 100; i++) {
            boolean even = Task3_MutualRecursion.isEven(i);
            boolean odd = Task3_MutualRecursion.isOdd(i);
            
            assertNotEquals("For " + i + ", isEven and isOdd should be opposite", even, odd);
        }
    }
    
    /**
     * Test correctness against modulo operator
     */
    @Test
    public void testAgainstModulo() {
        System.out.println("Testing correctness against modulo operator:");
        
        for (int i = -1000; i <= 1000; i++) {
            boolean expectedEven = (Math.abs(i) % 2 == 0);
            boolean actualEven = Task3_MutualRecursion.isEven(i);
            
            assertEquals("For " + i + ", isEven should match modulo result", 
                expectedEven, actualEven);
        }
    }
    
    /**
     * Test large positive numbers
     */
    @Test
    public void testLargePositiveNumbers() {
        System.out.println("Testing large positive numbers:");
        
        int[] largeNumbers = {
            100000, 100001, 500000, 500001, 
            1000000, 1000001, 10000000, 10000001
        };
        
        for (int num : largeNumbers) {
            boolean expectedEven = (num % 2 == 0);
            assertEquals("For " + num + ", isEven should be " + expectedEven,
                expectedEven, Task3_MutualRecursion.isEven(num));
        }
    }
    
    /**
     * Test large negative numbers
     */
    @Test
    public void testLargeNegativeNumbers() {
        System.out.println("Testing large negative numbers:");
        
        int[] largeNumbers = {
            -100000, -100001, -500000, -500001, 
            -1000000, -1000001, -10000000, -10000001
        };
        
        for (int num : largeNumbers) {
            boolean expectedEven = (Math.abs(num) % 2 == 0);
            assertEquals("For " + num + ", isEven should be " + expectedEven,
                expectedEven, Task3_MutualRecursion.isEven(num));
        }
    }
    
    /**
     * Test boundary values near zero
     */
    @Test
    public void testBoundaryNearZero() {
        System.out.println("Testing boundary values near zero:");
        
        assertTrue("2 should be even", Task3_MutualRecursion.isEven(2));
        assertTrue("1 should be odd", Task3_MutualRecursion.isOdd(1));
        assertTrue("-1 should be odd", Task3_MutualRecursion.isOdd(-1));
        assertTrue("-2 should be even", Task3_MutualRecursion.isEven(-2));
    }
    
    /**
     * Main method to run tests without JUnit runner (for convenience)
     */
    public static void main(String[] args) {
        System.out.println("=== JUNIT TEST SUITE FOR MUTUAL RECURSION ===\n");
        
        Task3_MutualRecursionTest test = new Task3_MutualRecursionTest();
        
        try {
            test.setUp();
            test.testZero();
            test.tearDown();
            
            test.setUp();
            test.testPositiveEvenNumbers();
            test.tearDown();
            
            test.setUp();
            test.testPositiveOddNumbers();
            test.tearDown();
            
            test.setUp();
            test.testNegativeEvenNumbers();
            test.tearDown();
            
            test.setUp();
            test.testNegativeOddNumbers();
            test.tearDown();
            
            test.setUp();
            test.testNegativeOne();
            test.tearDown();
            
            test.setUp();
            test.testPositiveOne();
            test.tearDown();
            
            test.setUp();
            test.testMaxValue();
            test.tearDown();
            
            test.setUp();
            test.testMinValue();
            test.tearDown();
            
            test.setUp();
            test.testConsistency();
            test.tearDown();
            
            test.setUp();
            test.testAgainstModulo();
            test.tearDown();
            
            test.setUp();
            test.testLargePositiveNumbers();
            test.tearDown();
            
            test.setUp();
            test.testLargeNegativeNumbers();
            test.tearDown();
            
            test.setUp();
            test.testBoundaryNearZero();
            test.tearDown();
            
            System.out.println("✓ ALL TESTS PASSED!");
            
        } catch (AssertionError e) {
            System.err.println("✗ TEST FAILED: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

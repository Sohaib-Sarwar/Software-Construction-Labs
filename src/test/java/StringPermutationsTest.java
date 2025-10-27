import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * JUnit 5 test class for StringPermutations.
 * 
 * Tests cover:
 * - Base cases (empty string, single character)
 * - Recursive algorithm correctness
 * - Iterative algorithm correctness
 * - Duplicate handling
 * - Edge conditions (null input, special characters)
 * - Performance comparison
 * 
 * @author Lab 08 - Software Construction
 * @version 2.0 (JUnit 5)
 */
@DisplayName("StringPermutations Tests")
class StringPermutationsTest {
    
    private StringPermutations permGeneratorWithDuplicates;
    private StringPermutations permGeneratorWithoutDuplicates;
    
    /**
     * Sets up the test environment before each test.
     */
    @BeforeEach
    public void setUp() {
        permGeneratorWithDuplicates = new StringPermutations(true);
        permGeneratorWithoutDuplicates = new StringPermutations(false);
    }
    
    // ==================== BASE CASE TESTS ====================
    
    /**
     * Test Case 1: Empty string (base case)
     * Expected: Returns list with one empty string
     */
    @Test
    @DisplayName("Empty string recursive should return single empty permutation")
    void testEmptyStringRecursive() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("");
        
        assertEquals(1, results.size(), "Should return one permutation for empty string");
        assertEquals("", results.get(0), "Permutation should be empty string");
    }
    
    /**
     * Test Case 2: Empty string with iterative algorithm
     * Expected: Returns list with one empty string
     */
    @Test
    @DisplayName("Empty string iterative should return single empty permutation")
    void testEmptyStringIterative() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsIterative("");
        
        assertEquals(1, results.size(), "Should return one permutation for empty string");
        assertEquals("", results.get(0), "Permutation should be empty string");
    }
    
    /**
     * Test Case 3: Single character
     * Expected: Returns list with one permutation (the character itself)
     */
    @Test
    @DisplayName("Single character recursive should return one permutation")
    void testSingleCharacterRecursive() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("A");
        
        assertEquals(1, results.size(), "Should return one permutation");
        assertEquals("A", results.get(0), "Permutation should be 'A'");
    }
    
    /**
     * Test Case 4: Single character with iterative algorithm
     * Expected: Returns list with one permutation
     */
    @Test
    @DisplayName("Single character iterative should return one permutation")
    void testSingleCharacterIterative() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsIterative("A");
        
        assertEquals(1, results.size(), "Should return one permutation");
        assertEquals("A", results.get(0), "Permutation should be 'A'");
    }
    
    // ==================== RECURSIVE ALGORITHM TESTS ====================
    
    /**
     * Test Case 5: Two characters - recursive
     * Expected: Returns 2! = 2 permutations
     */
    @Test
    @DisplayName("Two characters recursive should return 2 permutations")
    void testTwoCharactersRecursive() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("AB");
        
        assertEquals(2, results.size(), "Should return 2 permutations");
        assertTrue(results.contains("AB"), "Should contain 'AB'");
        assertTrue(results.contains("BA"), "Should contain 'BA'");
    }
    
    /**
     * Test Case 6: Three characters - recursive
     * Expected: Returns 3! = 6 permutations
     */
    @Test
    @DisplayName("Three characters recursive should return 6 permutations")
    void testThreeCharactersRecursive() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("ABC");
        
        assertEquals(6, results.size(), "Should return 6 permutations");
        
        Set<String> expected = new HashSet<>();
        expected.add("ABC");
        expected.add("ACB");
        expected.add("BAC");
        expected.add("BCA");
        expected.add("CAB");
        expected.add("CBA");
        
        Set<String> actual = new HashSet<>(results);
        assertEquals(expected, actual, "Should contain all expected permutations");
    }
    
    /**
     * Test Case 7: Four characters - recursive
     * Expected: Returns 4! = 24 permutations
     */
    @Test
    @DisplayName("Four characters recursive should return 24 permutations")
    void testFourCharactersRecursive() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("ABCD");
        
        assertEquals(24, results.size(), "Should return 24 permutations");
        
        // Verify all permutations are unique
        Set<String> uniquePerms = new HashSet<>(results);
        assertEquals(24, uniquePerms.size(), "All permutations should be unique");
    }
    
    // ==================== ITERATIVE ALGORITHM TESTS ====================
    
    /**
     * Test Case 8: Two characters - iterative
     * Expected: Returns 2 permutations
     */
    @Test
    @DisplayName("Two characters iterative should return 2 permutations")
    void testTwoCharactersIterative() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsIterative("AB");
        
        assertEquals(2, results.size(), "Should return 2 permutations");
        assertTrue(results.contains("AB"), "Should contain 'AB'");
        assertTrue(results.contains("BA"), "Should contain 'BA'");
    }
    
    /**
     * Test Case 9: Three characters - iterative
     * Expected: Returns 6 permutations
     */
    @Test
    @DisplayName("Three characters iterative should return 6 permutations")
    void testThreeCharactersIterative() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsIterative("ABC");
        
        assertEquals(6, results.size(), "Should return 6 permutations");
        
        Set<String> expected = new HashSet<>();
        expected.add("ABC");
        expected.add("ACB");
        expected.add("BAC");
        expected.add("BCA");
        expected.add("CAB");
        expected.add("CBA");
        
        Set<String> actual = new HashSet<>(results);
        assertEquals(expected, actual, "Should contain all expected permutations");
    }
    
    /**
     * Test Case 10: Four characters - iterative
     * Expected: Returns 24 permutations
     */
    @Test
    @DisplayName("Four characters iterative should return 24 permutations")
    void testFourCharactersIterative() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsIterative("ABCD");
        
        assertEquals(24, results.size(), "Should return 24 permutations");
        
        Set<String> uniquePerms = new HashSet<>(results);
        assertEquals(24, uniquePerms.size(), "All permutations should be unique");
    }
    
    // ==================== DUPLICATE HANDLING TESTS ====================
    
    /**
     * Test Case 11: String with duplicate characters - include duplicates
     * Expected: Returns all permutations including duplicates
     */
    @Test
    @DisplayName("Duplicate characters with duplicates should return all permutations")
    void testDuplicateCharactersWithDuplicates() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("AAB");
        
        // AAB has 3! = 6 permutations when treating duplicates as distinct
        assertEquals(6, results.size(), "Should return 6 permutations (including duplicates)");
    }
    
    /**
     * Test Case 12: String with duplicate characters - exclude duplicates
     * Expected: Returns only unique permutations
     */
    @Test
    @DisplayName("Duplicate characters without duplicates should return unique permutations only")
    void testDuplicateCharactersWithoutDuplicates() {
        List<String> results = permGeneratorWithoutDuplicates.generatePermutationsRecursive("AAB");
        
        // Unique permutations: AAB, ABA, BAA (3 permutations)
        assertEquals(3, results.size(), "Should return 3 unique permutations");
        
        Set<String> uniquePerms = new HashSet<>(results);
        assertEquals(3, uniquePerms.size(), "All returned permutations should be unique");
        
        assertTrue(results.contains("AAB"), "Should contain 'AAB'");
        assertTrue(results.contains("ABA"), "Should contain 'ABA'");
        assertTrue(results.contains("BAA"), "Should contain 'BAA'");
    }
    
    /**
     * Test Case 13: All identical characters - exclude duplicates
     * Expected: Returns single permutation
     */
    @Test
    @DisplayName("All identical characters should return single permutation")
    void testAllIdenticalCharacters() {
        List<String> results = permGeneratorWithoutDuplicates.generatePermutationsRecursive("AAA");
        
        assertEquals(1, results.size(), "Should return 1 unique permutation");
        assertEquals("AAA", results.get(0), "Permutation should be 'AAA'");
    }
    
    /**
     * Test Case 14: Duplicate handling with iterative algorithm
     * Expected: Same behavior as recursive algorithm
     */
    @Test
    @DisplayName("Duplicate handling iterative should match recursive behavior")
    void testDuplicateHandlingIterative() {
        List<String> results = permGeneratorWithoutDuplicates.generatePermutationsIterative("AAB");
        
        assertEquals(3, results.size(), "Should return 3 unique permutations");
        
        Set<String> uniquePerms = new HashSet<>(results);
        assertEquals(3, uniquePerms.size(), "All returned permutations should be unique");
    }
    
    // ==================== EDGE CONDITION TESTS ====================
    
    /**
     * Test Case 15: Null input - recursive
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Null input recursive should throw IllegalArgumentException")
    void testNullInputRecursive() {
        assertThrows(IllegalArgumentException.class,
            () -> permGeneratorWithDuplicates.generatePermutationsRecursive(null),
            "Should throw exception for null input");
    }
    
    /**
     * Test Case 16: Null input - iterative
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Null input iterative should throw IllegalArgumentException")
    void testNullInputIterative() {
        assertThrows(IllegalArgumentException.class,
            () -> permGeneratorWithDuplicates.generatePermutationsIterative(null),
            "Should throw exception for null input");
    }
    
    /**
     * Test Case 17: String with numbers
     * Expected: Generates permutations correctly
     */
    @Test
    @DisplayName("String with numbers should generate permutations correctly")
    void testStringWithNumbers() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("123");
        
        assertEquals(6, results.size(), "Should return 6 permutations");
        assertTrue(results.contains("123"), "Should contain '123'");
        assertTrue(results.contains("321"), "Should contain '321'");
    }
    
    /**
     * Test Case 18: String with special characters
     * Expected: Generates permutations correctly
     */
    @Test
    @DisplayName("String with special characters should generate permutations")
    void testStringWithSpecialCharacters() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("!@#");
        
        assertEquals(6, results.size(), "Should return 6 permutations");
        assertTrue(results.contains("!@#"), "Should contain '!@#'");
    }
    
    /**
     * Test Case 19: Mixed case letters
     * Expected: Treats uppercase and lowercase as different
     */
    @Test
    @DisplayName("Mixed case should treat upper and lower as different characters")
    void testMixedCase() {
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive("Aa");
        
        assertEquals(2, results.size(), "Should return 2 permutations");
        assertTrue(results.contains("Aa"), "Should contain 'Aa'");
        assertTrue(results.contains("aA"), "Should contain 'aA'");
    }
    
    // ==================== ALGORITHM COMPARISON TESTS ====================
    
    /**
     * Test Case 20: Recursive and iterative produce same results
     * Expected: Both algorithms generate the same set of permutations
     */
    @Test
    @DisplayName("Recursive and iterative should produce equivalent results")
    void testRecursiveAndIterativeEquivalence() {
        String input = "ABCD";
        
        List<String> recursiveResults = permGeneratorWithDuplicates.generatePermutationsRecursive(input);
        List<String> iterativeResults = permGeneratorWithDuplicates.generatePermutationsIterative(input);
        
        assertEquals(recursiveResults.size(), iterativeResults.size(),
                    "Both should produce same number of permutations");
        
        Set<String> recursiveSet = new HashSet<>(recursiveResults);
        Set<String> iterativeSet = new HashSet<>(iterativeResults);
        
        assertEquals(recursiveSet, iterativeSet,
                    "Both should produce the same set of permutations");
    }
    
    /**
     * Test Case 21: Both algorithms with duplicates
     * Expected: Consistent behavior across both implementations
     */
    @Test
    @DisplayName("Both algorithms should handle duplicates consistently")
    void testBothAlgorithmsWithDuplicates() {
        String input = "AAB";
        
        List<String> recursiveResults = permGeneratorWithoutDuplicates.generatePermutationsRecursive(input);
        List<String> iterativeResults = permGeneratorWithoutDuplicates.generatePermutationsIterative(input);
        
        Set<String> recursiveSet = new HashSet<>(recursiveResults);
        Set<String> iterativeSet = new HashSet<>(iterativeResults);
        
        assertEquals(recursiveSet, iterativeSet,
                    "Both should produce the same unique permutations");
    }
    
    /**
     * Test Case 22: Performance comparison doesn't throw exceptions
     * Expected: Performance comparison runs successfully
     */
    @Test
    @DisplayName("Performance comparison should complete successfully")
    void testPerformanceComparison() {
        String report = permGeneratorWithDuplicates.comparePerformance("ABC");
        
        assertNotNull(report, "Performance report should not be null");
        assertTrue(report.contains("ABC"), "Report should contain 'ABC'");
        assertTrue(report.contains("Recursive"), "Report should mention Recursive");
        assertTrue(report.contains("Iterative"), "Report should mention Iterative");
    }
    
    /**
     * Test Case 23: Performance comparison with null input
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Performance comparison with null should throw exception")
    void testPerformanceComparisonNullInput() {
        assertThrows(IllegalArgumentException.class,
            () -> permGeneratorWithDuplicates.comparePerformance(null),
            "Should throw exception for null input");
    }
    
    // ==================== CORRECTNESS VERIFICATION TESTS ====================
    
    /**
     * Test Case 24: All permutations have same length as input
     * Expected: Every permutation has length equal to input string
     */
    @Test
    @DisplayName("All permutations should have same length as input")
    void testPermutationLength() {
        String input = "ABCD";
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive(input);
        
        for (String perm : results) {
            assertEquals(input.length(), perm.length(),
                        "Each permutation should have same length as input");
        }
    }
    
    /**
     * Test Case 25: All permutations contain same characters
     * Expected: Every permutation is an anagram of the input
     */
    @Test
    @DisplayName("All permutations should be anagrams of input")
    void testPermutationsAreAnagrams() {
        String input = "ABC";
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive(input);
        
        for (String perm : results) {
            assertTrue(areAnagrams(input, perm),
                      "Each permutation should be an anagram of input");
        }
    }
    
    /**
     * Helper method to check if two strings are anagrams.
     */
    private boolean areAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        
        char[] chars1 = str1.toCharArray();
        char[] chars2 = str2.toCharArray();
        
        java.util.Arrays.sort(chars1);
        java.util.Arrays.sort(chars2);
        
        return java.util.Arrays.equals(chars1, chars2);
    }
    
    /**
     * Test Case 26: Verify factorial count
     * Expected: For n distinct characters, should produce n! permutations
     */
    @Test
    @DisplayName("Factorial count verification for different string lengths")
    void testFactorialCount() {
        // Test with different lengths
        testFactorialForLength(1, 1);   // 1! = 1
        testFactorialForLength(2, 2);   // 2! = 2
        testFactorialForLength(3, 6);   // 3! = 6
        testFactorialForLength(4, 24);  // 4! = 24
        testFactorialForLength(5, 120); // 5! = 120
    }
    
    /**
     * Helper method to test factorial count for a given string length.
     */
    private void testFactorialForLength(int length, int expectedCount) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append((char)('A' + i));
        }
        
        List<String> results = permGeneratorWithDuplicates.generatePermutationsRecursive(sb.toString());
        
        assertEquals(expectedCount, results.size(),
                    "String of length " + length + " should produce " + expectedCount + " permutations");
    }
}

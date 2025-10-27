import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * JUnit 5 test class for RecursiveFileSearch.
 * 
 * Tests cover:
 * - Base cases (empty directory, file not found)
 * - Recursive steps (nested directories)
 * - Edge conditions (null inputs, invalid paths, special characters)
 * - Case sensitivity
 * - Multiple file search
 * - File occurrence counting
 * 
 * @author Lab 08 - Software Construction
 * @version 2.0 (JUnit 5)
 */
@DisplayName("RecursiveFileSearch Tests")
class RecursiveFileSearchTest {
    
    private Path tempDir;
    private RecursiveFileSearch searcher;
    
    /**
     * Sets up the test environment before each test.
     * Creates a temporary directory structure for testing.
     */
    @BeforeEach
    public void setUp() throws IOException {
        // Create temporary directory
        tempDir = Files.createTempDirectory("test_recursive_search");
        
        // Create test directory structure:
        // tempDir/
        //   ├── file1.txt
        //   ├── File1.txt (different case)
        //   ├── test.java
        //   ├── subdir1/
        //   │   ├── file2.txt
        //   │   ├── test.java
        //   │   └── subdir2/
        //   │       └── file1.txt
        //   └── subdir3/
        //       └── document.pdf
        
        // Root level files
        Files.createFile(tempDir.resolve("file1.txt"));
        Files.createFile(tempDir.resolve("File1.txt")); // Different case
        Files.createFile(tempDir.resolve("test.java"));
        
        // Subdirectory 1
        Path subdir1 = Files.createDirectory(tempDir.resolve("subdir1"));
        Files.createFile(subdir1.resolve("file2.txt"));
        Files.createFile(subdir1.resolve("test.java"));
        
        // Subdirectory 2 (nested)
        Path subdir2 = Files.createDirectory(subdir1.resolve("subdir2"));
        Files.createFile(subdir2.resolve("file1.txt"));
        
        // Subdirectory 3
        Path subdir3 = Files.createDirectory(tempDir.resolve("subdir3"));
        Files.createFile(subdir3.resolve("document.pdf"));
        Files.createFile(subdir3.resolve("unique.txt")); // File that appears only once
        
        // Initialize searcher with case-sensitive search by default
        searcher = new RecursiveFileSearch(true);
    }
    
    /**
     * Cleans up the test environment after each test.
     */
    @AfterEach
    public void tearDown() throws IOException {
        // Delete temporary directory and all its contents
        deleteDirectory(tempDir.toFile());
    }
    
    /**
     * Helper method to recursively delete a directory.
     */
    private void deleteDirectory(File directory) {
        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isDirectory()) {
                    deleteDirectory(file);
                } else {
                    file.delete();
                }
            }
        }
        directory.delete();
    }
    
    // ==================== BASE CASE TESTS ====================
    
    /**
     * Test Case 1: Search in empty directory
     * Expected: Returns empty list
     */
    @Test
    @DisplayName("Search in empty directory should return empty list")
    public void testSearchInEmptyDirectory() throws IOException {
        Path emptyDir = Files.createTempDirectory("empty_dir");
        
        List<String> results = searcher.searchFile(emptyDir.toString(), "file.txt");
        
        assertTrue(results.isEmpty(), "Should return empty list for empty directory");
        
        emptyDir.toFile().delete();
    }
    
    /**
     * Test Case 2: File not found
     * Expected: Returns empty list
     */
    @Test
    @DisplayName("Search for non-existent file should return empty list")
    public void testFileNotFound() {
        List<String> results = searcher.searchFile(tempDir.toString(), "nonexistent.txt");
        
        assertTrue(results.isEmpty(), "Should return empty list when file not found");
    }
    
    /**
     * Test Case 3: File found at root level and subdirectory
     * Expected: Returns list with two paths (one at root, one in subdir1)
     */
    @Test
    @DisplayName("Search for file in multiple levels should find all occurrences")
    public void testFileFoundAtMultipleLevels() {
        List<String> results = searcher.searchFile(tempDir.toString(), "test.java");
        
        assertFalse(results.isEmpty(), "Should find the file");
        assertEquals(2, results.size(), "Should find exactly two files (root and subdir1)");
        
        // Verify at least one ends with test.java
        boolean hasTestJava = false;
        for (String path : results) {
            if (path.endsWith("test.java")) {
                hasTestJava = true;
                break;
            }
        }
        assertTrue(hasTestJava, "At least one path should end with test.java");
    }
    
    /**
     * Test Case 3b: Single unique file found
     * Expected: Returns list with exactly one path
     */
    @Test
    @DisplayName("Search for unique file should return single result")
    public void testSingleUniqueFile() {
        List<String> results = searcher.searchFile(tempDir.toString(), "unique.txt");
        
        assertFalse(results.isEmpty(), "Should find the file");
        assertEquals(1, results.size(), "Should find exactly one file");
        assertTrue(results.get(0).endsWith("unique.txt"), "Path should end with unique.txt");
        assertTrue(results.get(0).contains("subdir3"), "Path should contain subdir3");
    }
    
    // ==================== RECURSIVE STEP TESTS ====================
    
    /**
     * Test Case 4: File found in nested subdirectory
     * Expected: Returns list with path to file in subdirectory
     */
    @Test
    @DisplayName("Find file in nested subdirectory")
    void testFileInNestedDirectory() {
        List<String> results = searcher.searchFile(tempDir.toString(), "file2.txt");
        
        assertEquals(1, results.size(), "Should find exactly one file");
        assertTrue(results.get(0).contains("subdir1"), "Path should contain subdir1");
    }
    
    /**
     * Test Case 5: Multiple occurrences of same file
     * Expected: Returns list with all occurrences
     */
    @Test
    @DisplayName("Find multiple occurrences of same file")
    void testMultipleOccurrences() {
        List<String> results = searcher.searchFile(tempDir.toString(), "file1.txt");
        
        assertEquals(2, results.size(), "Should find two occurrences (case-sensitive)");
        
        int count = searcher.countOccurrences(tempDir.toString(), "file1.txt");
        assertEquals(2, count, "Occurrence count should be 2");
    }
    
    /**
     * Test Case 6: Deeply nested file
     * Expected: Finds file in deeply nested structure
     */
    @Test
    @DisplayName("Find file in deeply nested structure")
    void testDeeplyNestedFile() {
        List<String> results = searcher.searchFile(tempDir.toString(), "file1.txt");
        
        boolean foundInSubdir2 = results.stream()
            .anyMatch(path -> path.contains("subdir2"));
        
        assertTrue(foundInSubdir2, "Should find file in deeply nested directory");
    }
    
    // ==================== EDGE CONDITION TESTS ====================
    
    /**
     * Test Case 7: Null file name
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Null file name should throw IllegalArgumentException")
    void testNullFileName() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchFile(tempDir.toString(), null),
            "Should throw exception for null file name");
    }
    
    /**
     * Test Case 8: Empty file name
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Empty file name should throw IllegalArgumentException")
    void testEmptyFileName() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchFile(tempDir.toString(), ""),
            "Should throw exception for empty file name");
    }
    
    /**
     * Test Case 9: Whitespace-only file name
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Whitespace-only file name should throw IllegalArgumentException")
    void testWhitespaceFileName() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchFile(tempDir.toString(), "   "),
            "Should throw exception for whitespace file name");
    }
    
    /**
     * Test Case 10: Directory does not exist
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Non-existent directory should throw IllegalArgumentException")
    void testNonExistentDirectory() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchFile("/nonexistent/path", "file.txt"),
            "Should throw exception for non-existent directory");
    }
    
    /**
     * Test Case 11: Path is a file, not a directory
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("File path instead of directory should throw IllegalArgumentException")
    void testPathIsFile() {
        String filePath = tempDir.resolve("file1.txt").toString();
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchFile(filePath, "test.txt"),
            "Should throw exception when path is a file");
    }
    
    // ==================== CASE SENSITIVITY TESTS ====================
    
    /**
     * Test Case 12: Case-sensitive search (default)
     * Expected: Only finds exact match
     */
    @Test
    @DisplayName("Case-sensitive search should find exact matches only")
    void testCaseSensitiveSearch() {
        RecursiveFileSearch caseSensitiveSearcher = new RecursiveFileSearch(true);
        
        List<String> results = caseSensitiveSearcher.searchFile(tempDir.toString(), "file1.txt");
        
        assertEquals(2, results.size(), "Should find 2 occurrences (file1.txt only, not File1.txt)");
        
        // Verify none of the results are File1.txt
        boolean hasFile1WithCapital = results.stream()
            .anyMatch(path -> path.endsWith("File1.txt"));
        
        assertFalse(hasFile1WithCapital, "Should not find File1.txt in case-sensitive search");
    }
    
    /**
     * Test Case 13: Case-insensitive search
     * Expected: Finds all case variations
     */
    @Test
    @DisplayName("Case-insensitive search should find all case variations")
    void testCaseInsensitiveSearch() {
        RecursiveFileSearch caseInsensitiveSearcher = new RecursiveFileSearch(false);
        
        List<String> results = caseInsensitiveSearcher.searchFile(tempDir.toString(), "file1.txt");
        
        assertEquals(3, results.size(), "Should find 3 occurrences (file1.txt and File1.txt)");
    }
    
    /**
     * Test Case 14: Case-insensitive with uppercase query
     * Expected: Finds all case variations
     */
    @Test
    @DisplayName("Case-insensitive search with uppercase query should find all variations")
    void testCaseInsensitiveUppercaseQuery() {
        RecursiveFileSearch caseInsensitiveSearcher = new RecursiveFileSearch(false);
        
        List<String> results = caseInsensitiveSearcher.searchFile(tempDir.toString(), "FILE1.TXT");
        
        assertEquals(3, results.size(), "Should find all case variations");
    }
    
    // ==================== MULTIPLE FILE SEARCH TESTS ====================
    
    /**
     * Test Case 15: Search for multiple files
     * Expected: Returns map with results for each file
     */
    @Test
    @DisplayName("Search for multiple files should return all results")
    void testMultipleFileSearch() {
        String[] fileNames = {"test.java", "file2.txt", "document.pdf"};
        
        Map<String, List<String>> results = searcher.searchMultipleFiles(tempDir.toString(), fileNames);
        
        assertAll("Multiple file search results",
            () -> assertEquals(3, results.size(), "Should have results for 3 files"),
            () -> assertEquals(2, results.get("test.java").size(), "test.java should have 2 occurrences"),
            () -> assertEquals(1, results.get("file2.txt").size(), "file2.txt should have 1 occurrence"),
            () -> assertEquals(1, results.get("document.pdf").size(), "document.pdf should have 1 occurrence")
        );
    }
    
    /**
     * Test Case 16: Multiple files with some not found
     * Expected: Returns map with empty lists for not found files
     */
    @Test
    @DisplayName("Multiple file search with some files not found")
    void testMultipleFileSearchWithNotFound() {
        String[] fileNames = {"test.java", "notfound.txt"};
        
        Map<String, List<String>> results = searcher.searchMultipleFiles(tempDir.toString(), fileNames);
        
        assertAll("Multiple file search with not found",
            () -> assertEquals(2, results.size(), "Should have results for 2 files"),
            () -> assertFalse(results.get("test.java").isEmpty(), "test.java should be found"),
            () -> assertTrue(results.get("notfound.txt").isEmpty(), "notfound.txt should not be found")
        );
    }
    
    /**
     * Test Case 17: Null array for multiple file search
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Null array for multiple file search should throw exception")
    void testMultipleFileSearchNullArray() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchMultipleFiles(tempDir.toString(), null),
            "Should throw exception for null array");
    }
    
    /**
     * Test Case 18: Empty array for multiple file search
     * Expected: Throws IllegalArgumentException
     */
    @Test
    @DisplayName("Empty array for multiple file search should throw exception")
    void testMultipleFileSearchEmptyArray() {
        assertThrows(IllegalArgumentException.class,
            () -> searcher.searchMultipleFiles(tempDir.toString(), new String[0]),
            "Should throw exception for empty array");
    }
    
    // ==================== OCCURRENCE COUNTING TESTS ====================
    
    /**
     * Test Case 19: Verify occurrence counting
     * Expected: Correct count of file occurrences
     */
    @Test
    @DisplayName("Verify accurate occurrence counting")
    void testOccurrenceCounting() {
        int count = searcher.countOccurrences(tempDir.toString(), "test.java");
        
        assertEquals(2, count, "test.java should appear 2 times");
    }
    
    /**
     * Test Case 20: Count occurrences of unique file
     * Expected: Count should be 1
     */
    @Test
    @DisplayName("Count occurrences of unique file")
    void testCountUniqueFile() {
        int count = searcher.countOccurrences(tempDir.toString(), "unique.txt");
        
        assertEquals(1, count, "unique.txt should appear exactly 1 time");
    }
    
    /**
     * Test Case 21: Count occurrences of non-existent file
     * Expected: Count should be 0
     */
    @Test
    @DisplayName("Count occurrences of non-existent file should return 0")
    void testCountNonExistentFile() {
        int count = searcher.countOccurrences(tempDir.toString(), "doesnotexist.txt");
        
        assertEquals(0, count, "Non-existent file should have 0 occurrences");
    }
}

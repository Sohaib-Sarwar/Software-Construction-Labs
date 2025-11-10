/**
 * Lab 09: Recursion-II
 * Task 2: Recursive File Size Calculator (Recursive Data)
 * 
 * This program demonstrates recursion on recursive data structures by
 * traversing directories and computing total file sizes with mutual recursion.
 * 
 * @author Sohaib
 * @studentId 465597
 * @section BESE14A
 */

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task2_FileSize {
    
    // File extensions to exclude (can be configured)
    private static Set<String> excludedExtensions = new HashSet<>();
    
    /**
     * Basic recursive method to calculate directory size
     * 
     * @param folder The folder to calculate size for
     * @return Total size in bytes
     */
    public static long getDirectorySize(File folder) {
        // Validation
        if (folder == null || !folder.exists()) {
            return 0;
        }
        
        // If it's a file, return its size
        if (folder.isFile()) {
            return folder.length();
        }
        
        // If it's a directory, recursively sum all contents
        long totalSize = 0;
        File[] files = folder.listFiles();
        
        if (files != null) {
            for (File file : files) {
                if (file.isFile()) {
                    totalSize += file.length();
                } else if (file.isDirectory()) {
                    // Recursive call for subdirectories
                    totalSize += getDirectorySize(file);
                }
            }
        }
        
        return totalSize;
    }
    
    /**
     * Enhanced version with file type exclusion
     * 
     * @param folder The folder to calculate size for
     * @param excludeExtensions Set of file extensions to exclude (e.g., ".tmp", ".log")
     * @return Total size in bytes
     */
    public static long getDirectorySizeWithExclusion(File folder, Set<String> excludeExtensions) {
        if (folder == null || !folder.exists()) {
            return 0;
        }
        
        if (folder.isFile()) {
            // Check if file should be excluded
            String fileName = folder.getName().toLowerCase();
            for (String ext : excludeExtensions) {
                if (fileName.endsWith(ext.toLowerCase())) {
                    return 0; // Exclude this file
                }
            }
            return folder.length();
        }
        
        long totalSize = 0;
        File[] files = folder.listFiles();
        
        if (files != null) {
            for (File file : files) {
                totalSize += getDirectorySizeWithExclusion(file, excludeExtensions);
            }
        }
        
        return totalSize;
    }
    
    /**
     * MUTUAL RECURSION IMPLEMENTATION
     * Method 1: Handles folder traversal
     * 
     * @param folder The folder to traverse
     * @return Total size in bytes
     */
    public static long traverseFolder(File folder) {
        if (folder == null || !folder.exists()) {
            return 0;
        }
        
        // If it's a directory, process all its contents
        if (folder.isDirectory()) {
            long totalSize = 0;
            File[] files = folder.listFiles();
            
            if (files != null) {
                for (File file : files) {
                    // Use mutual recursion: call processFile for each entry
                    totalSize += processFile(file);
                }
            }
            
            return totalSize;
        }
        
        // If it's a file, delegate to processFile
        return processFile(folder);
    }
    
    /**
     * MUTUAL RECURSION IMPLEMENTATION
     * Method 2: Processes individual files and calls traverseFolder for subdirectories
     * 
     * @param file The file to process
     * @return Size in bytes
     */
    public static long processFile(File file) {
        if (file == null || !file.exists()) {
            return 0;
        }
        
        // If it's a file, check exclusion and return size
        if (file.isFile()) {
            String fileName = file.getName().toLowerCase();
            for (String ext : excludedExtensions) {
                if (fileName.endsWith(ext.toLowerCase())) {
                    return 0; // Exclude this file
                }
            }
            return file.length();
        }
        
        // If it's a directory, use mutual recursion: call traverseFolder
        if (file.isDirectory()) {
            return traverseFolder(file);
        }
        
        return 0;
    }
    
    /**
     * Helper method to format bytes into readable format
     * 
     * @param bytes Size in bytes
     * @return Formatted string (B, KB, MB, GB, TB)
     */
    public static String formatSize(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        } else if (bytes < 1024 * 1024) {
            return String.format("%.2f KB", bytes / 1024.0);
        } else if (bytes < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", bytes / (1024.0 * 1024.0));
        } else if (bytes < 1024L * 1024L * 1024L * 1024L) {
            return String.format("%.2f GB", bytes / (1024.0 * 1024.0 * 1024.0));
        } else {
            return String.format("%.2f TB", bytes / (1024.0 * 1024.0 * 1024.0 * 1024.0));
        }
    }
    
    /**
     * Detailed analysis with helper method
     * Displays file count, directory count, and total size
     * 
     * @param folder The folder to analyze
     */
    public static void analyzeDirectory(File folder) {
        System.out.println("\n=== DIRECTORY ANALYSIS ===");
        System.out.println("Path: " + folder.getAbsolutePath());
        
        FileStats stats = new FileStats();
        analyzeDirectoryHelper(folder, stats, 0);
        
        System.out.println("\nResults:");
        System.out.println("  Total Files: " + stats.fileCount);
        System.out.println("  Total Directories: " + stats.dirCount);
        System.out.println("  Total Size: " + formatSize(stats.totalSize));
        System.out.println("  Largest File: " + stats.largestFileName + " (" + formatSize(stats.largestFileSize) + ")");
    }
    
    /**
     * Helper class to track statistics
     */
    static class FileStats {
        long totalSize = 0;
        int fileCount = 0;
        int dirCount = 0;
        long largestFileSize = 0;
        String largestFileName = "";
    }
    
    /**
     * Helper method for detailed analysis
     */
    private static void analyzeDirectoryHelper(File folder, FileStats stats, int depth) {
        if (folder == null || !folder.exists()) {
            return;
        }
        
        if (folder.isFile()) {
            stats.fileCount++;
            long size = folder.length();
            stats.totalSize += size;
            
            if (size > stats.largestFileSize) {
                stats.largestFileSize = size;
                stats.largestFileName = folder.getName();
            }
            return;
        }
        
        if (folder.isDirectory()) {
            stats.dirCount++;
            File[] files = folder.listFiles();
            
            if (files != null) {
                for (File file : files) {
                    analyzeDirectoryHelper(file, stats, depth + 1);
                }
            }
        }
    }
    
    /**
     * Display directory tree structure with sizes
     */
    public static void displayDirectoryTree(File folder, String indent) {
        if (folder == null || !folder.exists()) {
            return;
        }
        
        if (folder.isFile()) {
            System.out.println(indent + "📄 " + folder.getName() + " (" + formatSize(folder.length()) + ")");
            return;
        }
        
        if (folder.isDirectory()) {
            long size = getDirectorySize(folder);
            System.out.println(indent + "📁 " + folder.getName() + " (" + formatSize(size) + ")");
            
            File[] files = folder.listFiles();
            if (files != null) {
                Arrays.sort(files, (a, b) -> {
                    if (a.isDirectory() && !b.isDirectory()) return -1;
                    if (!a.isDirectory() && b.isDirectory()) return 1;
                    return a.getName().compareTo(b.getName());
                });
                
                for (File file : files) {
                    displayDirectoryTree(file, indent + "  ");
                }
            }
        }
    }
    
    /**
     * Configure file extensions to exclude
     */
    public static void setExcludedExtensions(String... extensions) {
        excludedExtensions.clear();
        for (String ext : extensions) {
            if (!ext.startsWith(".")) {
                ext = "." + ext;
            }
            excludedExtensions.add(ext.toLowerCase());
        }
    }
    
    /**
     * Demonstration of all methods
     */
    public static void demonstrateFileSizeCalculation() {
        System.out.println("\n\n=== RECURSIVE FILE SIZE CALCULATOR DEMO ===\n");
        
        // Get current directory as example
        File currentDir = new File(".");
        
        System.out.println("Current Directory: " + currentDir.getAbsolutePath());
        
        // Basic calculation
        System.out.println("\n--- Basic Calculation ---");
        long size1 = getDirectorySize(currentDir);
        System.out.println("Total size (basic): " + formatSize(size1));
        
        // With exclusions
        System.out.println("\n--- With Exclusions (.class, .tmp, .log) ---");
        Set<String> exclusions = new HashSet<>();
        exclusions.add(".class");
        exclusions.add(".tmp");
        exclusions.add(".log");
        long size2 = getDirectorySizeWithExclusion(currentDir, exclusions);
        System.out.println("Total size (with exclusions): " + formatSize(size2));
        System.out.println("Excluded: " + formatSize(size1 - size2));
        
        // Using mutual recursion
        System.out.println("\n--- Using Mutual Recursion ---");
        setExcludedExtensions(".class", ".tmp", ".log");
        long size3 = traverseFolder(currentDir);
        System.out.println("Total size (mutual recursion): " + formatSize(size3));
        
        // Detailed analysis
        analyzeDirectory(currentDir);
        
        // Display tree (limited to avoid too much output)
        System.out.println("\n--- Directory Tree ---");
        displayDirectoryTree(currentDir, "");
    }
    
    /**
     * Test with sample directory creation
     */
    public static void createTestDirectory() {
        System.out.println("\n=== CREATING TEST DIRECTORY ===\n");
        
        File testDir = new File("test_directory");
        if (testDir.exists()) {
            System.out.println("Test directory already exists.");
        } else {
            testDir.mkdir();
            System.out.println("Created test directory: " + testDir.getAbsolutePath());
        }
        
        // Create subdirectories
        new File(testDir, "subdir1").mkdir();
        new File(testDir, "subdir2").mkdir();
        new File(testDir, "subdir1/nested").mkdir();
        
        // Note: We can't create files with content without writing,
        // but we can analyze existing directories
        System.out.println("Test directory structure created.");
        System.out.println("You can manually add files to test the functionality.");
    }
    
    /**
     * Compare recursive approaches
     */
    public static void compareApproaches() {
        System.out.println("\n=== COMPARING RECURSIVE APPROACHES ===\n");
        
        File testDir = new File(".");
        
        // Basic recursion
        long start1 = System.nanoTime();
        long size1 = getDirectorySize(testDir);
        long end1 = System.nanoTime();
        
        // Mutual recursion
        long start2 = System.nanoTime();
        long size2 = traverseFolder(testDir);
        long end2 = System.nanoTime();
        
        System.out.println("Basic Recursion:");
        System.out.println("  Size: " + formatSize(size1));
        System.out.println("  Time: " + (end1 - start1) / 1000000.0 + " ms");
        
        System.out.println("\nMutual Recursion:");
        System.out.println("  Size: " + formatSize(size2));
        System.out.println("  Time: " + (end2 - start2) / 1000000.0 + " ms");
        
        System.out.println("\nBoth methods should produce the same result: " + (size1 == size2));
    }
    
    /**
     * Main method to run demonstrations
     */
    public static void main(String[] args) {
        demonstrateFileSizeCalculation();
        compareApproaches();
        
        // Example usage with specific directory
        System.out.println("\n=== QUICK EXAMPLE ===");
        System.out.println("To analyze a specific directory, modify the code or pass as argument.");
        System.out.println("Example: File myDir = new File(\"path/to/directory\");");
        System.out.println("         long size = getDirectorySize(myDir);");
        System.out.println("         System.out.println(formatSize(size));");
    }
}

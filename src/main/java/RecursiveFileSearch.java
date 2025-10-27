import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * RecursiveFileSearch - A program that recursively searches for files within a directory
 * and its subdirectories.
 * 
 * Specifications:
 * - searchFile(File directory, String fileName, boolean caseSensitive): 
 *   Recursively searches for a file in the given directory and subdirectories.
 *   Returns a list of all matching file paths.
 *   
 * - searchMultipleFiles(File directory, List<String> fileNames, boolean caseSensitive):
 *   Searches for multiple files in a single run.
 *   Returns a mapping of file names to their found paths.
 *   
 * - countOccurrences(File directory, String fileName, boolean caseSensitive):
 *   Counts how many times a specific file appears in the directory tree.
 *   Returns the count of occurrences.
 *   
 * Base Cases:
 * - If directory is null or not a directory, return empty result
 * - If directory has no files, return empty result
 * 
 * Recursive Step:
 * - Process each file in the current directory
 * - For subdirectories, recursively call the search function
 */
public class RecursiveFileSearch {
    
    /**
     * Searches for a file recursively in the given directory and subdirectories.
     * 
     * @param directory The directory to search in
     * @param fileName The name of the file to search for
     * @param caseSensitive Whether the search should be case-sensitive
     * @return List of full paths where the file was found
     * @throws IllegalArgumentException if directory is null or fileName is null/empty
     */
    public List<String> searchFile(File directory, String fileName, boolean caseSensitive) {
        // Input validation
        if (directory == null) {
            throw new IllegalArgumentException("Directory cannot be null");
        }
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        
        List<String> results = new ArrayList<>();
        searchFileHelper(directory, fileName, caseSensitive, results);
        return results;
    }
    
    /**
     * Helper method for recursive file search.
     * 
     * @param directory The current directory being searched
     * @param fileName The file name to search for
     * @param caseSensitive Whether the search is case-sensitive
     * @param results The list to accumulate found file paths
     */
    private void searchFileHelper(File directory, String fileName, boolean caseSensitive, List<String> results) {
        // Base case: if not a directory or doesn't exist
        if (!directory.exists() || !directory.isDirectory()) {
            return;
        }
        
        // Get all files and subdirectories
        File[] files = directory.listFiles();
        
        // Base case: empty directory
        if (files == null || files.length == 0) {
            return;
        }
        
        // Process each file/directory
        for (File file : files) {
            if (file.isFile()) {
                // Check if this file matches
                boolean matches = caseSensitive ? 
                    file.getName().equals(fileName) : 
                    file.getName().equalsIgnoreCase(fileName);
                    
                if (matches) {
                    results.add(file.getAbsolutePath());
                }
            } else if (file.isDirectory()) {
                // Recursive step: search in subdirectory
                searchFileHelper(file, fileName, caseSensitive, results);
            }
        }
    }
    
    /**
     * Searches for multiple files in a single run.
     * 
     * @param directory The directory to search in
     * @param fileNames List of file names to search for
     * @param caseSensitive Whether the search should be case-sensitive
     * @return List of SearchResult objects containing file names and their paths
     * @throws IllegalArgumentException if directory is null or fileNames is null/empty
     */
    public List<SearchResult> searchMultipleFiles(File directory, List<String> fileNames, boolean caseSensitive) {
        if (directory == null) {
            throw new IllegalArgumentException("Directory cannot be null");
        }
        if (fileNames == null || fileNames.isEmpty()) {
            throw new IllegalArgumentException("File names list cannot be null or empty");
        }
        
        List<SearchResult> results = new ArrayList<>();
        
        for (String fileName : fileNames) {
            if (fileName != null && !fileName.trim().isEmpty()) {
                List<String> paths = searchFile(directory, fileName, caseSensitive);
                results.add(new SearchResult(fileName, paths));
            }
        }
        
        return results;
    }
    
    /**
     * Counts the number of times a specific file appears in the directory tree.
     * 
     * @param directory The directory to search in
     * @param fileName The file name to count
     * @param caseSensitive Whether the search should be case-sensitive
     * @return The count of occurrences
     * @throws IllegalArgumentException if directory is null or fileName is null/empty
     */
    public int countOccurrences(File directory, String fileName, boolean caseSensitive) {
        List<String> results = searchFile(directory, fileName, caseSensitive);
        return results.size();
    }
    
    /**
     * Main method to run the file search from command line.
     * Usage: java RecursiveFileSearch <directory_path> <file_name> [case_sensitive]
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: java RecursiveFileSearch <directory_path> <file_name> [case_sensitive]");
            System.out.println("  case_sensitive: true or false (default: false)");
            return;
        }
        
        String directoryPath = args[0];
        String fileName = args[1];
        boolean caseSensitive = false;
        
        if (args.length >= 3) {
            caseSensitive = Boolean.parseBoolean(args[2]);
        }
        
        RecursiveFileSearch searcher = new RecursiveFileSearch();
        File directory = new File(directoryPath);
        
        try {
            System.out.println("Searching for '" + fileName + "' in '" + directoryPath + "'...");
            System.out.println("Case sensitive: " + caseSensitive);
            System.out.println();
            
            List<String> results = searcher.searchFile(directory, fileName, caseSensitive);
            
            if (results.isEmpty()) {
                System.out.println("File not found.");
            } else {
                System.out.println("Found " + results.size() + " occurrence(s):");
                for (String path : results) {
                    System.out.println("  " + path);
                }
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Inner class to represent search results for multiple files.
     */
    public static class SearchResult {
        private final String fileName;
        private final List<String> paths;
        
        public SearchResult(String fileName, List<String> paths) {
            this.fileName = fileName;
            this.paths = paths;
        }
        
        public String getFileName() {
            return fileName;
        }
        
        public List<String> getPaths() {
            return paths;
        }
        
        public int getCount() {
            return paths.size();
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("File: ").append(fileName).append("\n");
            sb.append("Occurrences: ").append(paths.size()).append("\n");
            if (!paths.isEmpty()) {
                sb.append("Paths:\n");
                for (String path : paths) {
                    sb.append("  ").append(path).append("\n");
                }
            }
            return sb.toString();
        }
    }
}

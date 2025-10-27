# Lab 08: Recursion - Software Construction

## Overview
This project implements two recursive programming tasks along with comprehensive JUnit test suites:
1. **Recursive File Search** - Search for files in a directory tree recursively
2. **String Permutations** - Generate all permutations of a string using both recursive and iterative algorithms

## Project Structure
```
SC_Lab08_Sohaib/
├── src/
│   ├── RecursiveFileSearch.java
│   └── StringPermutations.java
├── test/
│   ├── RecursiveFileSearchTest.java
│   └── StringPermutationsTest.java
├── lib/
│   └── (JUnit JAR files - to be added)
├── README.md
├── compile.bat
├── run_tests.bat
└── examples.bat
```

## Prerequisites
- Java Development Kit (JDK) 8 or higher
- JUnit 4.x (for running tests)

## Setup Instructions

### 1. Download JUnit
Download the following JUnit JAR files and place them in the `lib/` directory:
- `junit-4.13.2.jar`
- `hamcrest-core-1.3.jar`

**Download Links:**
- JUnit: https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar
- Hamcrest: https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar

### 2. Compile the Project
Use the provided batch file or compile manually:

**Windows (PowerShell/Command Prompt):**
```powershell
# Compile source files
javac -d bin src\*.java

# Compile test files
javac -d bin -cp "bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" test\*.java
```

**Or simply run:**
```powershell
.\compile.bat
```

## Task 1: Recursive File Search

### Description
A program that recursively searches for files within a directory and its subdirectories.

### Features
- Single file search  
- Multiple file search  
- Case-sensitive and case-insensitive search modes  
- File occurrence counting  
- Error handling for invalid paths  
- Comprehensive specifications  

### Specifications

#### `searchFile(String directoryPath, String fileName)`
- **Requires:** `directoryPath` is a valid path to an existing directory; `fileName` is not null or empty
- **Effects:** Searches recursively through the directory tree for the specified file
- **Returns:** List of full paths where the file was found (empty list if not found)
- **Throws:** `IllegalArgumentException` if directory doesn't exist or fileName is invalid

#### Recursive Algorithm
**Base Case:** If current file matches the target file, add it to results  
**Recursive Step:** If current file is a directory, recursively search all files within it

### Usage Examples

```powershell
# Basic search (case-sensitive by default)
java -cp bin RecursiveFileSearch "C:\Users\Documents" "report.pdf"

# Case-insensitive search
java -cp bin RecursiveFileSearch "C:\Users\Documents" "report.pdf" -i

# Search for multiple files
java -cp bin RecursiveFileSearch "C:\Users\Documents" "file1.txt" "file2.java" "report.pdf"

# Multiple files with case-insensitive search
java -cp bin RecursiveFileSearch "C:\Users\Documents" "file1.txt" "file2.java" -i
```

### Output Example
```
Searching in directory: C:\Users\Documents
Case-sensitive: true
Files to search: [report.pdf]
----------------------------------------
Found 'report.pdf' at:
  C:\Users\Documents\2023\report.pdf
  C:\Users\Documents\backup\report.pdf

Total occurrences: 2
```

## Task 2: String Permutations

### Description
A program that generates all permutations of a given string using both recursive and iterative algorithms.

### Features
- Recursive permutation generation (backtracking)  
- Iterative permutation generation (Heap's algorithm)  
- Duplicate handling (include/exclude)  
- Performance comparison  
- Time complexity analysis  

### Specifications

#### `generatePermutationsRecursive(String str)`
- **Requires:** Input string is not null
- **Effects:** Generates all permutations using backtracking recursion
- **Returns:** List of all permutations (unique if includeDuplicates is false)
- **Time Complexity:** O(n! × n) where n is the length of the string
- **Space Complexity:** O(n! × n) for storing results + O(n) for recursion stack

#### Recursive Algorithm
**Base Case:** When index reaches the end of the array, we have a complete permutation  
**Recursive Step:** For each position from index to end:
1. Swap current position with index
2. Recursively generate permutations for remaining positions
3. Backtrack by swapping back

### Time Complexity Analysis

#### Recursive Approach
- **Time Complexity:** O(n! × n)
  - There are n! permutations
  - Each permutation takes O(n) time to create
- **Space Complexity:** O(n! × n) to store all permutations + O(n) for recursion stack
- **Advantages:** More intuitive, easier to understand
- **Disadvantages:** Recursion overhead, stack space usage

#### Iterative Approach (Heap's Algorithm)
- **Time Complexity:** O(n! × n)
  - Same as recursive approach
- **Space Complexity:** O(n! × n) to store results + O(n) for auxiliary array
- **Advantages:** No recursion overhead, no stack overflow risk
- **Disadvantages:** More complex to understand

#### Performance Comparison
For large strings (n ≥ 8):
- Both algorithms have similar time complexity
- Iterative may have slightly better performance due to no recursion overhead
- The difference is typically within 10-20% for most inputs
- Memory usage is comparable for both approaches

### Usage Examples

```powershell
# Basic usage (recursive, no duplicates)
java -cp bin StringPermutations "ABC"

# Include duplicate permutations
java -cp bin StringPermutations "AAB" -d

# Use iterative algorithm
java -cp bin StringPermutations "ABC" -i

# Compare performance of both algorithms
java -cp bin StringPermutations "ABCD" -c

# Iterative with duplicates
java -cp bin StringPermutations "AAB" -i -d
```

### Output Example
```
Input string: "ABC"
Include duplicates: false
----------------------------------------
Algorithm: Recursive
Total permutations: 6

Permutations:
1. ABC
2. ACB
3. BAC
4. BCA
5. CAB
6. CBA
```

### Performance Comparison Output
```
Performance Comparison for string: "ABCD"
String length: 4
Expected permutations: 24

Recursive Approach:
  Time: 1.234 ms
  Permutations generated: 24

Iterative Approach:
  Time: 1.156 ms
  Permutations generated: 24

Performance Ratio (Recursive/Iterative): 1.07
Similar performance
```

## Task 3: Testing Recursive Programs

### Test Coverage

#### RecursiveFileSearchTest (20 test cases)
**Base Cases:**
- Empty directory
- File not found
- Single file at root level

**Recursive Steps:**
- Files in nested subdirectories
- Multiple occurrences
- Deeply nested structures

**Edge Conditions:**
- Null/empty file names
- Non-existent directories
- Invalid paths
- Case sensitivity variations
- Multiple file searches
- Occurrence counting

#### StringPermutationsTest (26 test cases)
**Base Cases:**
- Empty string
- Single character
- Two characters

**Recursive Algorithm:**
- Three and four character strings
- Correctness verification
- Factorial count verification

**Iterative Algorithm:**
- All test cases from recursive
- Algorithm equivalence

**Edge Conditions:**
- Null inputs
- Duplicate characters
- Special characters
- Mixed case
- Performance comparison

### Running Tests

**Run all tests:**
```powershell
# Using batch file
.\run_tests.bat

# Manual execution
java -cp "bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore RecursiveFileSearchTest StringPermutationsTest
```

**Run specific test class:**
```powershell
java -cp "bin;lib\junit-4.13.2.jar;lib\hamcrest-core-1.3.jar" org.junit.runner.JUnitCore RecursiveFileSearchTest
```

### Expected Test Results
```
JUnit version 4.13.2
..........................
Time: 0.XXX

OK (46 tests)
```

## Compilation and Execution Scripts

### compile.bat
Compiles all source and test files.

### run_tests.bat
Runs all JUnit tests.

### examples.bat
Runs example demonstrations of both programs.

## Key Concepts Demonstrated

### 1. Recursion Principles
- **Base Case:** Condition that stops recursion
- **Recursive Step:** Problem broken down into smaller subproblems
- **Backtracking:** Exploring all possibilities by trying and undoing

### 2. Software Construction Best Practices
- Clear specifications (requires, effects, returns, throws)
- Modular design with helper methods
- Comprehensive error handling
- Meaningful variable names and comments
- Unit testing for reliability

### 3. Algorithm Analysis
- Time complexity analysis
- Space complexity considerations
- Performance comparison between approaches
- Trade-offs between different implementations

## Common Issues and Solutions

### Issue 1: JUnit ClassNotFoundException
**Solution:** Ensure JUnit JARs are in the `lib/` directory and classpath is set correctly.

### Issue 2: Access Denied Errors
**Solution:** The program gracefully handles permission errors and continues searching other directories.

### Issue 3: Stack Overflow with Large Strings
**Solution:** Use the iterative algorithm for strings longer than 10 characters.

### Issue 4: Duplicate Permutations
**Solution:** Use the constructor parameter to control duplicate handling:
```java
StringPermutations generator = new StringPermutations(false); // Exclude duplicates
```

## Learning Outcomes

After completing this lab, you will be able to:
1. Design and implement recursive algorithms
2. Identify base cases and recursive steps
3. Write comprehensive specifications
4. Implement unit tests for recursive functions
5. Analyze time and space complexity
6. Compare recursive and iterative solutions
7. Handle edge cases and errors gracefully

## Author
Lab 08 - Software Construction  
Date: October 27, 2025

## References
- Recursion lecture materials on LMS
- JUnit 4 Documentation: https://junit.org/junit4/
- Java File I/O: https://docs.oracle.com/javase/tutorial/essential/io/
- Heap's Algorithm: https://en.wikipedia.org/wiki/Heap%27s_algorithm

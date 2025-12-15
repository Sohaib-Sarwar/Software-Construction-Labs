# SE-314 Software Construction - Lab 14: Concurrency

**Student**: Sohaib  
**Roll Number**: 465597  
**Class**: BESE 14A  
**Date**: December 15, 2025

## Lab Tasks Overview

This repository contains solutions for Lab 14 focusing on Concurrency concepts in Java.

---

## Lab Task 1: Introduction to Multithreading

**File**: `LabTask1_Multithreading.java`

### Objective
Create and execute multiple threads in Java.

### Implementation
- Created two threads using both `Runnable` interface and `Thread` class extension
- Thread 1: Prints numbers from 1 to 10
- Thread 2: Prints squares of numbers from 1 to 10
- Both threads run concurrently

### Key Concepts Demonstrated
- Thread creation using `Thread` class
- Thread creation using `Runnable` interface
- Basic multithreading behavior
- `start()` and `join()` methods

### How to Run
```bash
javac LabTask1_Multithreading.java
java LabTask1_Multithreading
```

---

## Lab Task 2: Thread Synchronization

**File**: `LabTask2_ThreadSynchronization.java`

### Objective
Implement thread synchronization to avoid race conditions.

### Implementation
- Created three threads that increment a shared counter
- Each thread increments the counter 100 times
- Used `synchronized` keyword to ensure thread safety
- Final counter value is exactly 300

### Key Concepts Demonstrated
- Race conditions
- `synchronized` keyword for thread safety
- Shared resources management
- Atomic operations

### How to Run
```bash
javac LabTask2_ThreadSynchronization.java
java LabTask2_ThreadSynchronization
```

---

## Lab Task 3: Concurrent Data Structures

**File**: `LabTask3_ConcurrentDataStructures.java`

### Objective
Implement and use thread-safe data structures.

### Implementation
- **Part 1**: Used `CopyOnWriteArrayList` for concurrent list operations
  - Multiple writer threads add elements
  - Multiple reader threads read the list concurrently
- **Part 2**: Used `ConcurrentHashMap` for concurrent map operations
  - Multiple threads perform put and get operations simultaneously

### Key Concepts Demonstrated
- `CopyOnWriteArrayList` for thread-safe list operations
- `ConcurrentHashMap` for thread-safe map operations
- Safe concurrent operations without explicit synchronization
- Iterator safety

### How to Run
```bash
javac LabTask3_ConcurrentDataStructures.java
java LabTask3_ConcurrentDataStructures
```

---

## Lab Task 4: Bank Transaction System

**File**: `LabTask4_BankTransactionSystem.java`

### Objective
Simulate a bank transaction system with concurrent deposits and withdrawals.

### Implementation
- Created a `BankAccount` class with thread-safe operations
- Used `AtomicInteger` for balance management
- Implemented synchronized withdrawal with balance checking
- Multiple client threads perform random deposits and withdrawals
- Ensures accurate final balance after all transactions

### Key Concepts Demonstrated
- Thread synchronization in real-world scenario
- `AtomicInteger` for atomic operations
- `synchronized` methods for critical sections
- Safe concurrent access to shared resources

### How to Run
```bash
javac LabTask4_BankTransactionSystem.java
java LabTask4_BankTransactionSystem
```

---

## Compilation and Execution Instructions

### Compile All Files
```bash
javac LabTask1_Multithreading.java
javac LabTask2_ThreadSynchronization.java
javac LabTask3_ConcurrentDataStructures.java
javac LabTask4_BankTransactionSystem.java
```

### Run Individual Tasks
```bash
java LabTask1_Multithreading
java LabTask2_ThreadSynchronization
java LabTask3_ConcurrentDataStructures
java LabTask4_BankTransactionSystem
```

---

## Learning Outcomes

Through these lab tasks, I have learned:

1. **Thread Creation**: Different methods to create and manage threads in Java
2. **Synchronization**: How to use `synchronized` keyword to prevent race conditions
3. **Concurrent Data Structures**: Usage of thread-safe collections like `CopyOnWriteArrayList` and `ConcurrentHashMap`
4. **Atomic Operations**: Using `AtomicInteger` for lock-free thread-safe operations
5. **Real-world Applications**: Implementing concurrent systems like banking applications

---

## Instructor Information

- **Instructor**: Dr. Sidra Sultana
- **Lab Engineer**: Mr. Aftab Farooq
- **Course**: SE-314: Software Construction
- **Lab**: Lab 14 - Concurrency

---

## Notes

All programs demonstrate:
- Proper thread management
- Thread safety mechanisms
- Output showing concurrent execution
- Clean separation of concerns
- Well-documented code

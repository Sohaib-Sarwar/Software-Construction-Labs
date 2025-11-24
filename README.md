# SE-314: Software Construction - Lab 11

## Abstract Data Type - II

**Course:** SE-314 Software Construction  
**Class:** BESE 14AB  
**Date:** November 24, 2025  
**Instructor:** Dr. Sidra Sultana  
**Lab Engineer:** Mr. Aftab Farooq

---

## Introduction

An **Abstract Data Type (ADT)** is like a black box. You know what it does—like a list that can add or remove items—but you don't know how it works inside. It hides the complex details and only shows the operations you can use. This makes it easier and safer to work with, without worrying about the internal mechanics.

This lab focuses on designing, implementing, and testing ADTs with emphasis on:
- **Immutability** and representation independence
- **Operation classification** (Creators, Producers, Observers, Mutators)
- **Comprehensive testing** using JUnit

---

## Project Structure

```
SC_Lab11_Sohaib/
├── src/
│   └── Fraction.java                    # Immutable Fraction ADT implementation
├── test/
│   └── FractionTest.java                # Comprehensive JUnit test suite
├── ADT_Operations_Classification.md     # Task 2: Classification of ADT operations
└── README.md                            # This file
```

---

## Lab Tasks

### Task 1: Designing and Implementing a Simple ADT ✅

**Objective:** Design, implement, and test a simple, immutable ADT in Java.

**Implementation:** `Fraction.java`
- **ADT:** Represents a rational number (numerator/denominator)
- **Immutability:** All fields are `private final`, no mutators
- **Representation Independence:** Internal representation is hidden
- **Automatic Simplification:** Fractions are automatically reduced to lowest terms
- **Invariants Enforced:** Denominator cannot be zero, always positive

**Operations Included:**

**Creators:**
- `Fraction(int numerator, int denominator)` - Constructor
- `Fraction.of(int value)` - Static factory for integers
- `Fraction.zero()` - Static factory for zero
- `Fraction.one()` - Static factory for one

**Producers:**
- `add(Fraction other)` - Returns new Fraction (sum)
- `subtract(Fraction other)` - Returns new Fraction (difference)
- `multiply(Fraction other)` - Returns new Fraction (product)
- `divide(Fraction other)` - Returns new Fraction (quotient)
- `reciprocal()` - Returns new Fraction (1/this)
- `negate()` - Returns new Fraction (-this)
- `abs()` - Returns new Fraction (absolute value)

**Observers:**
- `getNumerator()` - Returns the numerator
- `getDenominator()` - Returns the denominator
- `toDouble()` - Returns decimal representation
- `toString()` - Returns string representation
- `equals(Object obj)` - Checks equality
- `hashCode()` - Returns hash code

---

### Task 2: Deconstructing and Classifying ADT Operations ✅

**Objective:** Understand and classify operations of common Abstract Data Types.

**Implementation:** `ADT_Operations_Classification.md`

**Types Analyzed:**
1. **String** - Immutable character sequence
2. **ArrayList<Integer>** - Mutable resizable array
3. **HashSet<String>** - Mutable set with no duplicates

**Classification Categories:**
- **Creator** - Constructs new objects of the type
- **Producer** - Takes objects and produces new objects of same type
- **Observer** - Returns information without modifying state
- **Mutator** - Changes the state of the object

Each type includes 8-10 operations with detailed justifications for classifications.

---

### Task 3: Testing an ADT with JUnit ✅

**Objective:** Create a comprehensive test suite for the Fraction ADT.

**Implementation:** `FractionTest.java`

**Testing Strategy:**

**Constructor (Creator):**
- Partitions: positive/negative numerator, positive/negative denominator
- Edge cases: zero numerator, zero denominator (exception)
- Simplification testing

**add (Producer):**
- Partitions: positive + positive, positive + negative, negative + negative
- Edge cases: adding zero, result needs simplification
- Immutability verification

**multiply (Producer):**
- Partitions: positive × positive, positive × negative, negative × negative
- Edge cases: multiply by zero, multiply by one
- Immutability verification

**divide (Producer):**
- Partitions: positive ÷ positive, positive ÷ negative, negative ÷ negative
- Edge cases: divide by one, divide by zero (exception)

**Observers:**
- Test getNumerator(), getDenominator(), toDouble()
- Verify correct values after simplification
- Test toString(), equals(), hashCode()

**Total Test Cases:** 60+ comprehensive tests covering all methods and edge cases

---

## How to Compile and Run

### Compile the Fraction class:
```bash
javac -d bin src/Fraction.java
```

### Compile the test class (requires JUnit):
```bash
javac -cp ".;lib/junit-4.13.2.jar;lib/hamcrest-core-1.3.jar;bin" -d bin test/FractionTest.java
```

### Run the tests:
```bash
java -cp ".;lib/junit-4.13.2.jar;lib/hamcrest-core-1.3.jar;bin" org.junit.runner.JUnitCore FractionTest
```

**Note:** On Linux/Mac, replace semicolons (`;`) with colons (`:`) in the classpath.

---

## Key ADT Principles Demonstrated

### 1. **Immutability**
- All fields are `private final`
- No mutator methods
- All operations return new objects

### 2. **Representation Independence**
- Internal representation is completely hidden
- Clients interact only through public methods
- Can change implementation without breaking client code

### 3. **Representation Invariant**
- Denominator is never zero
- Denominator is always positive
- Fraction is always in simplified form (GCD = 1)

### 4. **Abstraction Function**
- `AF(numerator, denominator) = numerator / denominator`
- Maps representation to abstract value

### 5. **Safety from Rep Exposure**
- All fields are private and immutable
- No references to mutable objects escape
- Defensive copying where necessary

---

## Testing Approach

### **Partition Analysis**
- Divide input space into equivalence classes
- Test boundary conditions
- Test edge cases (zero, negative, overflow)

### **Using Observers to Test Creators and Producers**
- Create objects using creators
- Apply producers to generate new objects
- Verify correctness using observers (getNumerator, getDenominator)
- This ensures we test the complete ADT contract

### **Glass-box Testing**
- Tests designed with knowledge of implementation
- Ensure representation invariant is maintained
- Verify simplification occurs correctly

---

## Learning Outcomes

By completing this lab, you will:

1. ✅ **Design coherent and adequate ADT operations**
2. ✅ **Implement immutable ADTs with proper encapsulation**
3. ✅ **Classify operations into creators, producers, observers, and mutators**
4. ✅ **Write comprehensive test suites using partition analysis**
5. ✅ **Use observers to test creators and producers**
6. ✅ **Handle edge cases and exceptional conditions**
7. ✅ **Understand representation independence and invariants**

---

## Deliverables

1. ✅ **Fraction.java** - Complete immutable ADT implementation
2. ✅ **FractionTest.java** - Comprehensive JUnit test suite (60+ tests)
3. ✅ **ADT_Operations_Classification.md** - Classification table for String, ArrayList, HashSet

---

## Additional Notes

### **Why Immutability?**
- Thread-safe without synchronization
- Can be safely shared and cached
- Easier to reason about (no hidden state changes)
- Prevents bugs from unintended modifications

### **Why Simplification?**
- Canonical representation: `2/4` and `1/2` are represented the same way
- Makes equality testing simple and efficient
- Prevents denominator overflow in operations
- More intuitive for users

### **Error Handling**
- Division by zero throws `IllegalArgumentException`
- Reciprocal of zero throws `IllegalArgumentException`
- All invalid operations fail fast with clear error messages

---

## References

- MIT 6.005: Software Construction - Reading 9: Immutability
- Effective Java (3rd Edition) by Joshua Bloch - Item 17: Minimize mutability
- SE-314 Course Lectures on LMS

---

## Author

**Student Name:** [Your Name]  
**Roll Number:** [Your Roll Number]  
**Section:** BESE 14AB  
**Submission Date:** November 24, 2025

---

## Contact

For questions or issues, contact:
- **Lab Engineer:** Mr. Aftab Farooq (aftab.farooq@seecs.edu.pk)
- **Instructor:** Dr. Sidra Sultana

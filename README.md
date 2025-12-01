# Expression Abstract Data Type

## Overview

This project implements an immutable, recursive abstract data type (ADT) for representing polynomial expressions as abstract syntax trees (AST). The implementation follows rigorous software engineering principles including immutability, representation independence, and comprehensive testing.

## Project Structure

```
ps3/
├── src/
│   └── expressivo/
│       ├── Expression.java      # ADT interface with datatype definition
│       ├── Number.java          # Numeric constant variant
│       ├── Variable.java        # Variable variant
│       ├── Plus.java            # Addition operation variant
│       ├── Times.java           # Multiplication operation variant
│       ├── Commands.java        # Command implementations
│       └── Main.java            # Main entry point
├── test/
│   └── expressivo/
│       ├── ExpressionTest.java  # Comprehensive test suite
│       └── CommandsTest.java    # Command tests
├── lib/
│   └── antlr.jar               # ANTLR library for parsing
└── bin/                        # Compiled class files
```

## Abstract Data Type Definition

The Expression ADT is defined as a recursive union type:

```
Expression = Number(value:double)
           + Variable(name:String)
           + Plus(left:Expression, right:Expression)
           + Times(left:Expression, right:Expression)
```

### Variants

**Number**: Represents nonnegative numeric constants (integers and floating-point numbers)
- Immutable representation with private final double field
- Integers displayed without decimal point (e.g., "42" not "42.0")
- Structural equality treats 1 and 1.0 as equal

**Variable**: Represents case-sensitive variable names
- Immutable representation with private final String field
- Must be nonempty and contain only letters (a-z, A-Z)
- Case-sensitive comparison

**Plus**: Represents addition of two expressions
- Immutable representation with private final Expression fields
- Recursive structure for nested expressions
- Preserves grouping through parentheses in string representation

**Times**: Represents multiplication of two expressions
- Immutable representation with private final Expression fields
- Recursive structure for nested expressions
- Respects operator precedence in string representation

## Key Features

### Immutability
All Expression variants are immutable with private final fields, ensuring thread safety and preventing defensive copying.

### Structural Equality
Two expressions are equal if and only if:
1. They contain the same variables, numbers, and operators
2. These elements are in the same order (left-to-right)
3. They are grouped in the same way

Examples:
- `1 + x` equals `1 + x` but not `x + 1`
- `(3 + 4) + 5` does not equal `3 + (4 + 5)`
- `1 + x` equals `1.0 + x` (integer-decimal equivalence)

### Recursive Operations
All operations (toString, equals, hashCode) are implemented recursively without instanceof checks in hashCode, following ADT best practices.

### No Concrete Syntax in AST
Parentheses and whitespace from input are not stored in the AST. Grouping is represented by the tree structure itself.

## Documentation Standards

Each variant class includes:
- **Abstraction Function (AF)**: Maps representation to abstract value
- **Representation Invariant (RI)**: Constraints that must always hold
- **checkRep()**: Runtime verification of representation invariant
- **Safety from Rep Exposure**: Argument for why the implementation is safe
- **Javadoc Comments**: Complete documentation for all public methods

## Testing Strategy

The test suite employs systematic input partitioning:

### Number Tests
- Partitions: zero, positive integers, positive decimals
- Coverage: toString, equals (reflexive, symmetric, integer-decimal equivalence), hashCode

### Variable Tests
- Partitions: single letter, multiple letters, mixed case
- Coverage: toString, equals (case sensitivity), hashCode

### Plus Tests
- Partitions: Number+Number, Variable+Variable, Number+Variable, nested Plus, nested Times
- Coverage: toString formatting, structural equality, grouping preservation

### Times Tests
- Partitions: Number*Number, Variable*Variable, Number*Variable, nested expressions
- Coverage: toString formatting, operator precedence, structural equality

### Complex Expression Tests
- Multi-level nested expressions
- Mixed operators with different precedence
- Verification of concrete syntax independence

Total: 40+ comprehensive test cases

## Compilation and Execution

### Compile Source Files
```bash
javac -d bin -cp "lib\*" src\expressivo\Expression.java src\expressivo\Number.java src\expressivo\Variable.java src\expressivo\Plus.java src\expressivo\Times.java
```

### Compile Tests (requires JUnit)
```bash
javac -d bin -cp "lib\*;bin;junit.jar" test\expressivo\ExpressionTest.java
```

### Run Tests (requires JUnit)
```bash
java -cp "bin;lib\*;junit.jar;hamcrest.jar" org.junit.runner.JUnitCore expressivo.ExpressionTest
```

Note: JUnit library files are required but not included in the lib directory.

## Design Principles Applied

1. **Immutability**: All fields are private and final; no mutator methods
2. **Representation Independence**: Clients depend only on the Expression interface
3. **Recursive Structure**: Natural fit for hierarchical expression trees
4. **Fail Fast**: Constructor validation and assertion checking via checkRep()
5. **Contract-First Design**: Specifications written before implementation
6. **Comprehensive Testing**: Systematic partitioning with extensive coverage

## Implementation Notes

### toString() Format
- Binary operators surrounded by spaces: `"1 + 2"`, `"x * y"`
- Parentheses added to preserve grouping and precedence
- Minimal parentheses while maintaining correctness

### equals() Contract
- Reflexive: `e.equals(e)` is always true
- Symmetric: `e1.equals(e2)` implies `e2.equals(e1)`
- Transitive: Required by Object.equals() contract
- Consistent with hashCode: Equal objects have equal hash codes

### hashCode() Implementation
- No use of instanceof (delegated to recursive calls)
- Consistent with equals
- Uses prime number multiplication for combining hash values



## License

Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
Redistribution of original or derived work requires permission of course staff.

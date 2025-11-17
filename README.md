# Graph Abstract Data Type Implementation

## Project Overview

This project implements a mutable weighted directed graph Abstract Data Type (ADT) with labeled vertices as part of Problem Set 2. The implementation provides two distinct representations of the Graph interface, along with comprehensive test suites to ensure correctness and robustness.

## Academic Context

- **Course**: Software Construction
- **Assignment**: Problem Set 2
- **Focus**: Abstract Data Types, Testing, and Multiple Implementations
- **Language**: Java

## Project Structure

```
ps2/
├── src/
│   └── graph/
│       ├── Graph.java                    # Graph ADT interface
│       ├── ConcreteEdgesGraph.java       # Edge-list implementation
│       └── ConcreteVerticesGraph.java    # Adjacency-list implementation
├── test/
│   └── graph/
│       ├── GraphStaticTest.java          # Tests for static methods
│       ├── GraphInstanceTest.java        # Tests for instance methods
│       ├── ConcreteEdgesGraphTest.java   # Edge implementation tests
│       └── ConcreteVerticesGraphTest.java # Vertex implementation tests
└── README.md
```

## Graph ADT Specification

### Interface: `Graph<L>`

The Graph ADT represents a mutable weighted directed graph with labeled vertices. The type parameter `L` must be immutable.

### Core Operations

1. **`add(L vertex)`**: Add a vertex to the graph
2. **`set(L source, L target, int weight)`**: Add, update, or remove a weighted directed edge
3. **`remove(L vertex)`**: Remove a vertex and all its incident edges
4. **`vertices()`**: Retrieve all vertices in the graph
5. **`sources(L target)`**: Get all vertices with edges pointing to the target
6. **`targets(L source)`**: Get all vertices reachable from the source

## Implementation Approach

### Task 1: Comprehensive Test Suite

**Objective**: Develop thorough tests for the Graph ADT with String labels.

#### Testing Strategy

The test suite employs partition-based testing with the following coverage:

**Vertex Operations**:
- Adding new vertices
- Preventing duplicate vertices
- Removing vertices with no edges
- Removing vertices with incoming edges
- Removing vertices with outgoing edges
- Removing vertices with both incoming and outgoing edges
- Handling non-existent vertices

**Edge Operations**:
- Adding new edges with automatic vertex creation
- Updating existing edge weights
- Removing edges with zero weight
- Preventing removal of non-existent edges
- Validating edge directionality

**Query Operations**:
- Retrieving vertices from empty and populated graphs
- Querying sources and targets for vertices with various edge configurations
- Handling queries for non-existent vertices

#### Implementation Details

**File**: `GraphInstanceTest.java`

This abstract test class contains:
- Detailed testing strategy documentation
- 28 comprehensive test methods covering all Graph operations
- Partitioned test cases for edge cases and typical scenarios
- Abstract `emptyInstance()` method for testing multiple implementations

**Key Test Categories**:
1. **Vertex Addition Tests** (3 tests): Single vertex, duplicates, multiple vertices
2. **Edge Manipulation Tests** (5 tests): Creation, updates, removal, zero-weight handling
3. **Vertex Removal Tests** (5 tests): Various edge configurations, non-existent vertices
4. **Vertices Query Tests** (2 tests): Empty and populated graphs
5. **Sources Query Tests** (3 tests): No edges, multiple sources, non-existent targets
6. **Targets Query Tests** (3 tests): No edges, multiple targets, non-existent sources

### Task 2: Dual Graph Implementations

**Objective**: Implement the Graph ADT using two distinct internal representations.

#### Implementation 1: ConcreteEdgesGraph (Edge-List Representation)

**File**: `ConcreteEdgesGraph.java`

**Internal Representation**:
```java
private final Set<String> vertices = new HashSet<>();
private final List<Edge> edges = new ArrayList<>();
```

**Design Characteristics**:
- Maintains an explicit set of vertices
- Stores edges as a list of Edge objects
- Each Edge is an immutable object with source, target, and weight

**Abstraction Function**:
```
AF(vertices, edges) = A weighted directed graph where:
  - vertices is the set of all vertex labels
  - edges is the list of all directed edges with positive weights
  - Each edge connects a source to a target with a specific weight
```

**Representation Invariant**:
- Both vertices and edges collections are non-null
- All edges have non-null source and target vertices
- All edges have positive weights (weight > 0)
- Every edge's source and target exist in the vertices set
- No duplicate edges with the same source and target

**Rep Exposure Prevention**:
- All fields are private and final
- `vertices()` returns an unmodifiable view via `Collections.unmodifiableSet()`
- `sources()` and `targets()` return new HashMap instances
- Edge objects are immutable by design
- All modification methods maintain the representation invariant

**Key Methods Implemented**:

1. **`add(String vertex)`**:
   - Checks if vertex exists in the set
   - Adds vertex if not present
   - Returns true on successful addition, false if duplicate

2. **`set(String source, String target, int weight)`**:
   - Automatically adds source and target vertices if absent
   - Searches for existing edge between source and target
   - If weight is 0: removes the edge if it exists
   - If weight > 0: creates new edge or updates existing edge weight
   - Returns previous edge weight or 0 if no edge existed

3. **`remove(String vertex)`**:
   - Returns false if vertex not found
   - Uses iterator to safely remove all edges involving the vertex
   - Removes the vertex from the vertices set
   - Returns true on successful removal

4. **`vertices()`**:
   - Creates a new HashSet copy of vertices
   - Returns unmodifiable set view to prevent external modification

5. **`sources(String target)`**:
   - Iterates through edges list
   - Builds map of source vertices pointing to the target
   - Returns new HashMap with source labels as keys and weights as values

6. **`targets(String source)`**:
   - Iterates through edges list
   - Builds map of target vertices reachable from source
   - Returns new HashMap with target labels as keys and weights as values

7. **`toString()`**:
   - Provides human-readable representation
   - Shows vertex count, edge count, list of vertices, and formatted edges

8. **`checkRep()`**:
   - Asserts vertices and edges are non-null
   - Validates all edges connect existing vertices
   - Ensures all edge weights are positive
   - Verifies no duplicate edges exist

**Inner Class: Edge**

Represents an immutable weighted directed edge.

**Fields**:
```java
private final String source;
private final String target;
private final int weight;
```

**Constructor Validation**:
- Throws `IllegalArgumentException` if source or target is null
- Throws `IllegalArgumentException` if weight is non-positive

**Methods**:
- `getSource()`: Returns source vertex label
- `getTarget()`: Returns target vertex label
- `getWeight()`: Returns edge weight
- `toString()`: Returns format "source -> target (weight)"

**Edge Tests**: 10 test methods in `ConcreteEdgesGraphTest.java` covering:
- Valid construction
- Null source/target exceptions
- Zero/negative weight exceptions
- Getter method correctness
- String representation format

#### Implementation 2: ConcreteVerticesGraph (Adjacency-List Representation)

**File**: `ConcreteVerticesGraph.java`

**Internal Representation**:
```java
private final List<Vertex> vertices = new ArrayList<>();
```

**Design Characteristics**:
- Each Vertex object stores its label and outgoing edges
- Graph maintains a list of Vertex objects
- Edges are distributed across vertices (adjacency list pattern)

**Abstraction Function**:
```
AF(vertices) = A weighted directed graph where:
  - Each Vertex object represents a vertex with its label and outgoing edges
  - The graph consists of all vertices and all edges stored within Vertex objects
```

**Representation Invariant**:
- Vertices list is non-null
- All Vertex objects in the list are non-null
- No two vertices have the same label
- For every edge in any Vertex, the target vertex exists in the vertices list

**Rep Exposure Prevention**:
- Vertices field is private and final
- `vertices()` returns new unmodifiable Set
- `sources()` and `targets()` return new HashMap instances
- Vertex objects are not exposed outside the class
- All modification methods maintain the representation invariant

**Key Methods Implemented**:

1. **`findVertex(String label)`** (private helper):
   - Linear search through vertices list
   - Returns Vertex object with matching label or null

2. **`add(String vertex)`**:
   - Checks if vertex already exists using `findVertex()`
   - Creates new Vertex object and adds to list
   - Returns true if added, false if duplicate

3. **`set(String source, String target, int weight)`**:
   - Ensures both source and target vertices exist (adds if necessary)
   - Retrieves source Vertex object
   - Delegates edge manipulation to Vertex's `setEdge()` method
   - Returns previous edge weight

4. **`remove(String vertex)`**:
   - Finds vertex using `findVertex()`
   - Iterates through all vertices to remove incoming edges
   - Removes the vertex from the vertices list
   - Returns true if removed, false if not found

5. **`vertices()`**:
   - Iterates through Vertex objects extracting labels
   - Returns unmodifiable Set of vertex labels

6. **`sources(String target)`**:
   - Iterates through all Vertex objects
   - Checks each vertex's outgoing edges for the target
   - Builds map of source labels to edge weights

7. **`targets(String source)`**:
   - Finds source Vertex object
   - Returns copy of the vertex's targets map
   - Returns empty map if source vertex not found

8. **`toString()`**:
   - Shows total vertex count
   - Delegates to each Vertex's toString() for detailed representation

9. **`checkRep()`**:
   - Verifies vertices list is non-null
   - Ensures no duplicate vertex labels
   - Validates all edge targets exist as vertices

**Inner Class: Vertex**

Represents a mutable vertex with its label and outgoing edges.

**Fields**:
```java
private final String label;
private final Map<String, Integer> targets;
```

**Abstraction Function**:
```
AF(label, targets) = A vertex with label 'label' and outgoing edges
  to each vertex in targets.keySet() with weights targets.get(target)
```

**Representation Invariant**:
- Label is non-null
- Targets map is non-null
- All target labels are non-null
- All weights in targets map are positive

**Methods**:

1. **`Vertex(String label)`**:
   - Validates label is non-null
   - Initializes empty targets map
   - Throws `IllegalArgumentException` for null label

2. **`getLabel()`**:
   - Returns the vertex label

3. **`getTargets()`**:
   - Returns new HashMap copy of targets map
   - Prevents external modification of internal state

4. **`setEdge(String target, int weight)`**:
   - If weight is 0: removes edge if it exists
   - If weight > 0: adds or updates edge
   - Returns previous edge weight or 0

5. **`removeEdge(String target)`**:
   - Removes edge to specified target
   - Returns previous weight or 0 if edge didn't exist

6. **`toString()`**:
   - Format: "label -> [target1(weight1), target2(weight2), ...]"
   - Shows label with empty brackets if no outgoing edges

**Vertex Tests**: 13 test methods in `ConcreteVerticesGraphTest.java` covering:
- Valid and null label construction
- Label retrieval
- Edge addition, update, and removal
- Target queries
- String representation with and without edges

## Code Documentation Standards

All implementations include:

1. **Abstraction Functions**: Formal mapping from representation to abstract values
2. **Representation Invariants**: Constraints that must always hold
3. **Rep Exposure Analysis**: Documentation of how representation is protected
4. **Preconditions and Postconditions**: Method contracts clearly specified
5. **checkRep() Methods**: Runtime verification of representation invariants
6. **toString() Methods**: Human-readable representations for debugging

## Testing Methodology

### Test Organization

- **GraphStaticTest.java**: Tests the static `Graph.empty()` factory method
- **GraphInstanceTest.java**: Abstract test class with 28 tests for all instance methods
- **ConcreteEdgesGraphTest.java**: Extends GraphInstanceTest, adds 13 Edge-specific tests
- **ConcreteVerticesGraphTest.java**: Extends GraphInstanceTest, adds 16 Vertex-specific tests

### Test Execution

Both implementations inherit and run all tests from `GraphInstanceTest`, ensuring:
- Consistent behavior across implementations
- Complete API coverage
- Edge case handling
- Proper error conditions

### Coverage Summary

- **Total Test Methods**: 60+ test methods
- **Instance Method Tests**: 28 tests (run on both implementations)
- **ConcreteEdgesGraph-specific Tests**: 13 tests
- **ConcreteVerticesGraph-specific Tests**: 16 tests
- **Static Method Tests**: 3 tests

## Implementation Comparison

| Aspect | ConcreteEdgesGraph | ConcreteVerticesGraph |
|--------|-------------------|----------------------|
| **Primary Structure** | Edge list | Adjacency list |
| **Vertex Storage** | Explicit Set<String> | Implicit in List<Vertex> |
| **Edge Storage** | Centralized List<Edge> | Distributed in Vertex objects |
| **Space Efficiency** | More overhead for sparse graphs | More efficient for sparse graphs |
| **Time Complexity: add(v)** | O(1) average | O(n) worst case (duplicate check) |
| **Time Complexity: set(s,t,w)** | O(e) - must search edges | O(n) - find source vertex, then O(1) |
| **Time Complexity: remove(v)** | O(e) - check all edges | O(n×d) - check all vertices' edges |
| **Time Complexity: sources(t)** | O(e) - scan all edges | O(n×d) - check all vertices |
| **Time Complexity: targets(s)** | O(e) - scan all edges | O(n) find vertex, then O(1) |
| **Best Use Case** | Dense graphs, frequent global queries | Sparse graphs, frequent local queries |

*Legend: n = number of vertices, e = number of edges, d = average vertex degree*

## Key Design Decisions

1. **Immutability of Helper Classes**:
   - Edge class is completely immutable
   - Vertex class has immutable label but mutable edge map
   - Both designs prevent unintended side effects

2. **Defensive Copying**:
   - All public methods returning collections create new instances
   - Prevents clients from modifying internal representation

3. **Automatic Vertex Creation in set()**:
   - Simplifies client code
   - Ensures graph consistency
   - Follows principle of least astonishment

4. **Zero-Weight Edge Removal**:
   - Provides unified interface for edge manipulation
   - Eliminates need for separate removeEdge() method
   - Maintains graph sparsity

5. **Comprehensive Validation**:
   - Constructor validation in helper classes
   - Runtime checkRep() calls after modifications
   - Assertion-based verification for debugging

## Compilation and Execution

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- JUnit 4 library for testing
- Assertions enabled for runtime checks (`-ea` VM argument)

### Compilation Commands

```powershell
# Create bin directory
New-Item -ItemType Directory -Force -Path bin

# Compile source files
javac -d bin -sourcepath src src/graph/*.java

# Compile test files (assuming JUnit in classpath)
javac -d bin -cp "bin;path/to/junit.jar" -sourcepath test test/graph/*.java
```

### Running Tests

```powershell
# Run all tests
java -ea -cp "bin;path/to/junit.jar;path/to/hamcrest.jar" org.junit.runner.JUnitCore graph.ConcreteEdgesGraphTest
java -ea -cp "bin;path/to/junit.jar;path/to/hamcrest.jar" org.junit.runner.JUnitCore graph.ConcreteVerticesGraphTest
```

## Quality Assurance

### Code Quality Measures

- All methods include comprehensive documentation
- Representation invariants are formally documented and checked
- Abstraction functions clearly define the mapping to abstract values
- Rep exposure is prevented through defensive programming
- All edge cases are tested with dedicated test methods

### Testing Rigor

- Partition-based testing strategy
- Boundary value analysis
- Exception testing for invalid inputs
- Immutability verification
- Rep invariant checking

## Learning Outcomes

This project demonstrates proficiency in:

1. **Abstract Data Type Design**: Separating specification from implementation
2. **Multiple Implementations**: Two distinct representations of the same interface
3. **Software Testing**: Comprehensive test suite with systematic coverage
4. **Documentation Standards**: AF, RI, and rep exposure analysis
5. **Defensive Programming**: Input validation and rep invariant checking
6. **API Design**: Intuitive interface with clear contracts
7. **Object-Oriented Design**: Encapsulation, immutability, and information hiding

## Future Enhancements

Potential extensions to this implementation:

- Generic vertex labels (Graph<L> with L extends Comparable)
- Weighted vertex implementation
- Graph algorithms (shortest path, topological sort, cycle detection)
- Persistent graph representation (save/load from file)
- Graph visualization capabilities
- Performance optimization for large-scale graphs
- Thread-safe concurrent implementation

## Author Notes

This implementation prioritizes:
- **Correctness**: Extensive testing and invariant checking
- **Clarity**: Clear documentation and readable code
- **Maintainability**: Well-structured design with separation of concerns
- **Robustness**: Defensive programming and comprehensive error handling

All code adheres to the specifications provided in Problem Set 2 and demonstrates understanding of fundamental software construction principles.

---

**Date**: November 17, 2025  
**Assignment**: Problem Set 2 - Graph ADT Implementation  
**Language**: Java  
**Testing Framework**: JUnit 4

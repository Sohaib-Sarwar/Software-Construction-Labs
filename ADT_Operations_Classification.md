# Task 2: ADT Operations Classification

## Student Name: [Your Name Here]
## Course: SE-314 Software Construction
## Lab 11: Abstract Data Type - II

---

## Overview
This document classifies the operations of three Java ADT types: **String**, **ArrayList<Integer>**, and **HashSet<String>** into four categories:
- **Creator**: Constructs new objects of the type
- **Producer**: Takes objects of the type and produces new objects of the same type
- **Observer**: Returns information about the state without modifying it
- **Mutator**: Changes the state of the object

---

## 1. String

| Operation Name | Classification | Brief Justification |
|----------------|----------------|---------------------|
| `String(String original)` | Creator | Constructor that creates a new String object from an existing string. |
| `String.valueOf(int i)` | Creator | Static factory method that creates a new String from an integer value. |
| `concat(String str)` | Producer | Takes a String and produces a new String by concatenating without modifying the original. Strings are immutable, so this returns a new object. |
| `substring(int beginIndex, int endIndex)` | Producer | Takes a String and produces a new String containing a portion of the original. Returns a new String object. |
| `toUpperCase()` | Producer | Takes a String and produces a new String with all characters converted to uppercase. Original string remains unchanged. |
| `toLowerCase()` | Producer | Takes a String and produces a new String with all characters converted to lowercase. Demonstrates immutability. |
| `replace(char oldChar, char newChar)` | Producer | Takes a String and produces a new String with characters replaced. Returns a new String object rather than modifying the existing one. |
| `trim()` | Producer | Takes a String and produces a new String with leading and trailing whitespace removed. |
| `length()` | Observer | Returns the number of characters in the string without modifying it. Provides state information. |
| `charAt(int index)` | Observer | Returns the character at the specified index. Observes internal state without modification. |
| `isEmpty()` | Observer | Returns a boolean indicating whether the string has zero length. Pure observation of state. |
| `equals(Object anObject)` | Observer | Returns whether this string equals another object. Compares state without modification. |

### Detailed Justifications:

**concat(String str) - Producer**: This method is a producer because it takes a String object (this) and another String parameter, and produces a new String object that represents the concatenation of both. Since String is immutable in Java, it cannot modify the existing string, so it must create and return a new one. For example, `"Hello".concat(" World")` produces `"Hello World"` as a new String object.

**length() - Observer**: This method is an observer because it simply returns information about the current state of the String (the number of characters) without making any changes to the String object. It provides a way to query the state without side effects. For example, `"Hello".length()` returns `5` but doesn't change the string.

---

## 2. ArrayList<Integer>

| Operation Name | Classification | Brief Justification |
|----------------|----------------|---------------------|
| `ArrayList()` | Creator | Default constructor that creates a new empty ArrayList. |
| `ArrayList(Collection<? extends Integer> c)` | Creator | Constructor that creates a new ArrayList containing elements from the specified collection. |
| `subList(int fromIndex, int toIndex)` | Producer | Returns a view of the portion of the list as a new List object. While it's a view, it acts as a producer of a new list interface. |
| `clone()` | Producer | Creates and returns a shallow copy of the ArrayList, producing a new ArrayList object. |
| `add(Integer e)` | Mutator | Appends the specified element to the end of the list, modifying the internal state of the ArrayList. |
| `add(int index, Integer element)` | Mutator | Inserts the specified element at the specified position, shifting elements and modifying the list structure. |
| `remove(int index)` | Mutator | Removes the element at the specified position, modifying the list by changing its size and element positions. |
| `set(int index, Integer element)` | Mutator | Replaces the element at the specified position with the specified element, changing the list's internal state. |
| `clear()` | Mutator | Removes all elements from the list, drastically changing its state to empty. |
| `get(int index)` | Observer | Returns the element at the specified position without modifying the list. Pure observation. |
| `size()` | Observer | Returns the number of elements in the list without modification. Provides state information. |
| `isEmpty()` | Observer | Returns true if the list contains no elements. Observes state without changes. |
| `contains(Object o)` | Observer | Returns true if the list contains the specified element. Checks state without modification. |
| `indexOf(Object o)` | Observer | Returns the index of the first occurrence of the specified element, or -1 if not found. Pure observation. |

### Detailed Justifications:

**add(Integer e) - Mutator**: This method is a mutator because it modifies the internal state of the ArrayList by appending a new element to the end of the list. Unlike String's concat which returns a new String, this method changes the existing ArrayList object by increasing its size and adding a new element. For example, calling `list.add(5)` on an ArrayList changes that list permanently.

**size() - Observer**: This method is an observer because it returns the current number of elements in the ArrayList without making any modifications to the list. It's a read-only operation that provides information about the state. For example, `list.size()` returns the count but doesn't add, remove, or change any elements.

---

## 3. HashSet<String>

| Operation Name | Classification | Brief Justification |
|----------------|----------------|---------------------|
| `HashSet()` | Creator | Default constructor that creates a new empty HashSet. |
| `HashSet(Collection<? extends String> c)` | Creator | Constructor that creates a new HashSet containing elements from the specified collection. |
| `HashSet(int initialCapacity)` | Creator | Constructor that creates a new empty HashSet with the specified initial capacity. |
| `clone()` | Producer | Creates and returns a shallow copy of the HashSet, producing a new HashSet object. |
| `add(String e)` | Mutator | Adds the specified element to the set if it's not already present, modifying the set's contents. |
| `remove(Object o)` | Mutator | Removes the specified element from the set if present, changing the set's internal state. |
| `clear()` | Mutator | Removes all elements from the set, resetting it to an empty state. Significant state modification. |
| `size()` | Observer | Returns the number of elements in the set without modification. Provides state information. |
| `isEmpty()` | Observer | Returns true if the set contains no elements. Observes state without changes. |
| `contains(Object o)` | Observer | Returns true if the set contains the specified element. Checks membership without modification. |
| `iterator()` | Observer | Returns an iterator over the elements in the set. While the iterator can modify the set, the method itself only observes. |
| `toArray()` | Observer | Returns an array containing all elements in the set. Creates a new array but doesn't modify the set itself. |

### Detailed Justifications:

**add(String e) - Mutator**: This method is a mutator because it modifies the internal state of the HashSet by adding a new element to the set (if not already present). It changes the set's contents and returns a boolean indicating whether the set changed. For example, `set.add("hello")` modifies the set by including "hello" in its collection of elements.

**contains(Object o) - Observer**: This method is an observer because it checks whether a specific element exists in the HashSet without making any modifications to the set. It's a pure query operation that returns true or false based on membership. For example, `set.contains("hello")` checks membership but doesn't add, remove, or change any elements in the set.

---

## Summary

This classification exercise demonstrates how different ADTs organize their operations:

- **Immutable types** (like String) have no mutators; all operations that would modify the object instead return new objects (producers).
- **Mutable types** (like ArrayList and HashSet) have mutators that change the object's internal state directly.
- All types have observers to query their state and creators to construct new instances.
- Producers create new objects of the same type from existing ones, which is common in immutable types but also exists in mutable types (like clone()).

Understanding these classifications helps in designing and using ADTs effectively, ensuring proper encapsulation and clear contracts between the ADT and its clients.

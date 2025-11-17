/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

import org.junit.Test;

/**
 * Tests for instance methods of Graph.
 * 
 * <p>PS2 instructions: you MUST NOT add constructors, fields, or non-@Test
 * methods to this class, or change the spec of {@link #emptyInstance()}.
 * Your tests MUST only obtain Graph instances by calling emptyInstance().
 * Your tests MUST NOT refer to specific concrete implementations.
 */
public abstract class GraphInstanceTest {
    
    // Testing strategy
    //   Partition for add(vertex):
    //     - vertex not in graph -> returns true, vertex added
    //     - vertex already in graph -> returns false, graph unchanged
    //
    //   Partition for set(source, target, weight):
    //     - weight = 0: edge exists -> remove edge, return previous weight
    //     - weight = 0: edge doesn't exist -> no change, return 0
    //     - weight > 0: edge exists -> update weight, return previous weight
    //     - weight > 0: edge doesn't exist -> add edge, return 0
    //     - source/target not in graph -> add vertices and edge
    //
    //   Partition for remove(vertex):
    //     - vertex in graph with no edges -> remove vertex, return true
    //     - vertex in graph with incoming edges -> remove vertex and edges, return true
    //     - vertex in graph with outgoing edges -> remove vertex and edges, return true
    //     - vertex not in graph -> return false, no change
    //
    //   Partition for vertices():
    //     - empty graph -> empty set
    //     - graph with vertices -> set of all vertices
    //
    //   Partition for sources(target):
    //     - target not in graph -> empty map
    //     - target with no incoming edges -> empty map
    //     - target with incoming edges -> map of source vertices to weights
    //
    //   Partition for targets(source):
    //     - source not in graph -> empty map
    //     - source with no outgoing edges -> empty map
    //     - source with outgoing edges -> map of target vertices to weights
    
    /**
     * Overridden by implementation-specific test classes.
     * 
     * @return a new empty graph of the particular implementation being tested
     */
    public abstract Graph<String> emptyInstance();
    
    @Test(expected=AssertionError.class)
    public void testAssertionsEnabled() {
        assert false; // make sure assertions are enabled with VM argument: -ea
    }
    
    @Test
    public void testInitialVerticesEmpty() {
        assertEquals("expected new graph to have no vertices",
                Collections.emptySet(), emptyInstance().vertices());
    }
    
    // Tests for add()
    
    @Test
    public void testAddNewVertex() {
        Graph<String> graph = emptyInstance();
        assertTrue("expected add() to return true for new vertex", graph.add("A"));
        assertTrue("expected vertex to be in graph", graph.vertices().contains("A"));
        assertEquals("expected graph to have one vertex", 1, graph.vertices().size());
    }
    
    @Test
    public void testAddDuplicateVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        assertFalse("expected add() to return false for duplicate vertex", graph.add("A"));
        assertEquals("expected graph to still have one vertex", 1, graph.vertices().size());
    }
    
    @Test
    public void testAddMultipleVertices() {
        Graph<String> graph = emptyInstance();
        assertTrue(graph.add("A"));
        assertTrue(graph.add("B"));
        assertTrue(graph.add("C"));
        assertEquals("expected graph to have three vertices", 3, graph.vertices().size());
        assertTrue(graph.vertices().contains("A"));
        assertTrue(graph.vertices().contains("B"));
        assertTrue(graph.vertices().contains("C"));
    }
    
    // Tests for set()
    
    @Test
    public void testSetAddNewEdge() {
        Graph<String> graph = emptyInstance();
        int prevWeight = graph.set("A", "B", 5);
        assertEquals("expected previous weight to be 0 for new edge", 0, prevWeight);
        assertTrue("expected vertices to be added", graph.vertices().contains("A"));
        assertTrue("expected vertices to be added", graph.vertices().contains("B"));
    }
    
    @Test
    public void testSetUpdateEdgeWeight() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        int prevWeight = graph.set("A", "B", 10);
        assertEquals("expected previous weight to be 5", 5, prevWeight);
        assertEquals("expected new weight to be 10", 10, (int) graph.targets("A").get("B"));
    }
    
    @Test
    public void testSetRemoveEdgeWithZeroWeight() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        int prevWeight = graph.set("A", "B", 0);
        assertEquals("expected previous weight to be 5", 5, prevWeight);
        assertFalse("expected edge to be removed", graph.targets("A").containsKey("B"));
    }
    
    @Test
    public void testSetRemoveNonexistentEdge() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        int prevWeight = graph.set("A", "B", 0);
        assertEquals("expected previous weight to be 0 for nonexistent edge", 0, prevWeight);
    }
    
    @Test
    public void testSetAddsVerticesIfNotPresent() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 7);
        assertTrue("expected source vertex to be added", graph.vertices().contains("A"));
        assertTrue("expected target vertex to be added", graph.vertices().contains("B"));
    }
    
    // Tests for remove()
    
    @Test
    public void testRemoveExistingVertex() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        assertTrue("expected remove() to return true", graph.remove("A"));
        assertFalse("expected vertex to be removed", graph.vertices().contains("A"));
    }
    
    @Test
    public void testRemoveNonexistentVertex() {
        Graph<String> graph = emptyInstance();
        assertFalse("expected remove() to return false for nonexistent vertex", 
                    graph.remove("A"));
    }
    
    @Test
    public void testRemoveVertexWithOutgoingEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        graph.set("A", "C", 3);
        assertTrue(graph.remove("A"));
        assertFalse("expected vertex A to be removed", graph.vertices().contains("A"));
        assertTrue("expected edge A->B to be removed", graph.sources("B").isEmpty());
        assertTrue("expected edge A->C to be removed", graph.sources("C").isEmpty());
    }
    
    @Test
    public void testRemoveVertexWithIncomingEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "C", 5);
        graph.set("B", "C", 3);
        assertTrue(graph.remove("C"));
        assertFalse("expected vertex C to be removed", graph.vertices().contains("C"));
        assertTrue("expected edge A->C to be removed", graph.targets("A").isEmpty());
        assertTrue("expected edge B->C to be removed", graph.targets("B").isEmpty());
    }
    
    @Test
    public void testRemoveVertexWithBothIncomingAndOutgoingEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        graph.set("B", "C", 3);
        graph.set("C", "B", 7);
        assertTrue(graph.remove("B"));
        assertFalse(graph.vertices().contains("B"));
        assertTrue(graph.targets("A").isEmpty());
        assertTrue(graph.sources("C").isEmpty());
    }
    
    // Tests for vertices()
    
    @Test
    public void testVerticesEmptyGraph() {
        Graph<String> graph = emptyInstance();
        assertTrue("expected empty set for empty graph", graph.vertices().isEmpty());
    }
    
    @Test
    public void testVerticesAfterAdding() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        graph.add("C");
        Set<String> vertices = graph.vertices();
        assertEquals("expected 3 vertices", 3, vertices.size());
        assertTrue(vertices.contains("A"));
        assertTrue(vertices.contains("B"));
        assertTrue(vertices.contains("C"));
    }
    
    // Tests for sources()
    
    @Test
    public void testSourcesNoIncomingEdges() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        assertTrue("expected empty map for vertex with no incoming edges", 
                   graph.sources("A").isEmpty());
    }
    
    @Test
    public void testSourcesWithIncomingEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "C", 5);
        graph.set("B", "C", 3);
        Map<String, Integer> sources = graph.sources("C");
        assertEquals("expected 2 sources", 2, sources.size());
        assertEquals("expected weight 5 from A", 5, (int) sources.get("A"));
        assertEquals("expected weight 3 from B", 3, (int) sources.get("B"));
    }
    
    @Test
    public void testSourcesNonexistentVertex() {
        Graph<String> graph = emptyInstance();
        assertTrue("expected empty map for nonexistent vertex", 
                   graph.sources("X").isEmpty());
    }
    
    // Tests for targets()
    
    @Test
    public void testTargetsNoOutgoingEdges() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        assertTrue("expected empty map for vertex with no outgoing edges", 
                   graph.targets("A").isEmpty());
    }
    
    @Test
    public void testTargetsWithOutgoingEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        graph.set("A", "C", 3);
        Map<String, Integer> targets = graph.targets("A");
        assertEquals("expected 2 targets", 2, targets.size());
        assertEquals("expected weight 5 to B", 5, (int) targets.get("B"));
        assertEquals("expected weight 3 to C", 3, (int) targets.get("C"));
    }
    
    @Test
    public void testTargetsNonexistentVertex() {
        Graph<String> graph = emptyInstance();
        assertTrue("expected empty map for nonexistent vertex", 
                   graph.targets("X").isEmpty());
    }
    
    @Test
    public void testSetSelfLoop() {
        Graph<String> graph = emptyInstance();
        assertEquals(0, graph.set("A", "A", 5));
        assertEquals(5, (int) graph.targets("A").get("A"));
        assertEquals(5, (int) graph.sources("A").get("A"));
    }
    
    @Test
    public void testMultipleEdgesBetweenVertices() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        graph.set("B", "A", 10);
        
        assertEquals(5, (int) graph.targets("A").get("B"));
        assertEquals(10, (int) graph.targets("B").get("A"));
    }
    
    @Test
    public void testRemoveVertexWithSelfLoop() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "A", 5);
        graph.set("A", "B", 3);
        
        assertTrue(graph.remove("A"));
        assertFalse(graph.vertices().contains("A"));
        assertTrue(graph.sources("B").isEmpty());
    }
    
    @Test
    public void testVerticesReturnsUnmodifiableSet() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        
        Set<String> vertices = graph.vertices();
        try {
            vertices.add("C");
            fail("Expected UnsupportedOperationException");
        } catch (UnsupportedOperationException e) {
            // Expected behavior
        }
    }
    
    @Test
    public void testSourcesReturnsNewMap() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "C", 5);
        
        Map<String, Integer> sources1 = graph.sources("C");
        sources1.put("B", 10);
        
        Map<String, Integer> sources2 = graph.sources("C");
        assertFalse("modification should not affect graph", sources2.containsKey("B"));
    }
    
    @Test
    public void testTargetsReturnsNewMap() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        
        Map<String, Integer> targets1 = graph.targets("A");
        targets1.put("C", 10);
        
        Map<String, Integer> targets2 = graph.targets("A");
        assertFalse("modification should not affect graph", targets2.containsKey("C"));
    }
    
    @Test
    public void testComplexGraphOperations() {
        Graph<String> graph = emptyInstance();
        
        // Build a complex graph
        graph.set("A", "B", 1);
        graph.set("A", "C", 2);
        graph.set("B", "C", 3);
        graph.set("C", "D", 4);
        graph.set("D", "A", 5);
        
        // Verify structure
        assertEquals(4, graph.vertices().size());
        assertEquals(2, graph.targets("A").size());
        assertEquals(1, graph.targets("B").size());
        assertEquals(2, graph.sources("C").size());
        
        // Update an edge
        assertEquals(3, graph.set("B", "C", 10));
        assertEquals(10, (int) graph.targets("B").get("C"));
        
        // Remove a vertex
        assertTrue(graph.remove("C"));
        assertEquals(3, graph.vertices().size());
        assertEquals(1, graph.targets("A").size());
        assertTrue(graph.targets("B").isEmpty());
    }
    
}

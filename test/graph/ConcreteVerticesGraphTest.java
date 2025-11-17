/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import java.util.Map;

import org.junit.Test;

/**
 * Tests for ConcreteVerticesGraph.
 * 
 * This class runs the GraphInstanceTest tests against ConcreteVerticesGraph, as
 * well as tests for that particular implementation.
 * 
 * Tests against the Graph spec should be in GraphInstanceTest.
 */
public class ConcreteVerticesGraphTest extends GraphInstanceTest {
    
    /*
     * Provide a ConcreteVerticesGraph for tests in GraphInstanceTest.
     */
    @Override public Graph<String> emptyInstance() {
        return new ConcreteVerticesGraph();
    }
    
    /*
     * Testing ConcreteVerticesGraph...
     */
    
    // Testing strategy for ConcreteVerticesGraph.toString()
    //   - Empty graph
    //   - Graph with vertices only
    //   - Graph with vertices and edges
    
    @Test
    public void testToStringEmptyGraph() {
        Graph<String> graph = emptyInstance();
        String result = graph.toString();
        assertTrue("toString should mention vertices", result.contains("0 vertices"));
    }
    
    @Test
    public void testToStringWithVertices() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        String result = graph.toString();
        assertTrue("toString should show 2 vertices", result.contains("2 vertices"));
    }
    
    @Test
    public void testToStringWithEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        String result = graph.toString();
        assertTrue("toString should contain vertex A", result.contains("A"));
        assertTrue("toString should contain vertex B", result.contains("B"));
    }
    
    /*
     * Testing Vertex...
     */
    
    // Testing strategy for Vertex
    //   Constructor:
    //     - Valid label
    //     - Null label -> exception
    //   
    //   getLabel():
    //     - Returns correct label
    //   
    //   setEdge():
    //     - Add new edge (weight > 0) -> returns 0
    //     - Update existing edge -> returns previous weight
    //     - Remove edge (weight = 0) -> returns previous weight
    //   
    //   removeEdge():
    //     - Remove existing edge -> returns previous weight
    //     - Remove nonexistent edge -> returns 0
    //   
    //   getTargets():
    //     - No edges -> empty map
    //     - With edges -> correct map
    //   
    //   toString():
    //     - Vertex with no edges
    //     - Vertex with edges
    
    @Test
    public void testVertexConstructorValid() {
        Vertex vertex = new Vertex("A");
        assertEquals("A", vertex.getLabel());
        assertTrue("new vertex should have no edges", vertex.getTargets().isEmpty());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testVertexConstructorNullLabel() {
        new Vertex(null);
    }
    
    @Test
    public void testVertexGetLabel() {
        Vertex vertex = new Vertex("TestVertex");
        assertEquals("TestVertex", vertex.getLabel());
    }
    
    @Test
    public void testVertexSetEdgeNew() {
        Vertex vertex = new Vertex("A");
        int prev = vertex.setEdge("B", 5);
        assertEquals("previous weight should be 0 for new edge", 0, prev);
        assertEquals("edge weight should be 5", 5, (int) vertex.getTargets().get("B"));
    }
    
    @Test
    public void testVertexSetEdgeUpdate() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        int prev = vertex.setEdge("B", 10);
        assertEquals("previous weight should be 5", 5, prev);
        assertEquals("edge weight should be updated to 10", 10, (int) vertex.getTargets().get("B"));
    }
    
    @Test
    public void testVertexSetEdgeRemove() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        int prev = vertex.setEdge("B", 0);
        assertEquals("previous weight should be 5", 5, prev);
        assertFalse("edge should be removed", vertex.getTargets().containsKey("B"));
    }
    
    @Test
    public void testVertexRemoveEdgeExisting() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        int prev = vertex.removeEdge("B");
        assertEquals("previous weight should be 5", 5, prev);
        assertFalse("edge should be removed", vertex.getTargets().containsKey("B"));
    }
    
    @Test
    public void testVertexRemoveEdgeNonexistent() {
        Vertex vertex = new Vertex("A");
        int prev = vertex.removeEdge("B");
        assertEquals("previous weight should be 0", 0, prev);
    }
    
    @Test
    public void testVertexGetTargetsEmpty() {
        Vertex vertex = new Vertex("A");
        assertTrue("targets should be empty for new vertex", vertex.getTargets().isEmpty());
    }
    
    @Test
    public void testVertexGetTargetsWithEdges() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        vertex.setEdge("C", 3);
        Map<String, Integer> targets = vertex.getTargets();
        assertEquals("should have 2 targets", 2, targets.size());
        assertEquals("weight to B should be 5", 5, (int) targets.get("B"));
        assertEquals("weight to C should be 3", 3, (int) targets.get("C"));
    }
    
    @Test
    public void testVertexToStringNoEdges() {
        Vertex vertex = new Vertex("A");
        String result = vertex.toString();
        assertTrue("toString should contain label", result.contains("A"));
    }
    
    @Test
    public void testVertexToStringWithEdges() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        String result = vertex.toString();
        assertTrue("toString should contain source label", result.contains("A"));
        assertTrue("toString should contain target label", result.contains("B"));
        assertTrue("toString should contain weight", result.contains("5"));
    }
    
    @Test
    public void testVertexToStringWithMultipleEdges() {
        Vertex vertex = new Vertex("X");
        vertex.setEdge("Y", 10);
        vertex.setEdge("Z", 20);
        String result = vertex.toString();
        assertTrue("toString should contain source", result.contains("X"));
        assertTrue("toString should contain first target", result.contains("Y"));
        assertTrue("toString should contain second target", result.contains("Z"));
    }
    
    @Test
    public void testVertexGetTargetsDefensiveCopy() {
        Vertex vertex = new Vertex("A");
        vertex.setEdge("B", 5);
        Map<String, Integer> targets1 = vertex.getTargets();
        targets1.put("C", 10); // Try to modify returned map
        Map<String, Integer> targets2 = vertex.getTargets();
        assertFalse("modification should not affect internal state", targets2.containsKey("C"));
        assertEquals("should still have only one target", 1, targets2.size());
    }
    
    @Test
    public void testConcreteVerticesGraphAddMultipleVertices() {
        Graph<String> graph = emptyInstance();
        assertTrue(graph.add("A"));
        assertTrue(graph.add("B"));
        assertTrue(graph.add("C"));
        assertTrue(graph.add("D"));
        assertEquals(4, graph.vertices().size());
    }
    
    @Test
    public void testConcreteVerticesGraphComplexEdgePattern() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 1);
        graph.set("B", "C", 2);
        graph.set("C", "D", 3);
        graph.set("D", "A", 4);
        
        assertEquals(1, (int) graph.targets("A").get("B"));
        assertEquals(2, (int) graph.targets("B").get("C"));
        assertEquals(3, (int) graph.targets("C").get("D"));
        assertEquals(4, (int) graph.targets("D").get("A"));
    }
    
    @Test
    public void testConcreteVerticesGraphRemoveVertexFromCycle() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 1);
        graph.set("B", "C", 2);
        graph.set("C", "A", 3);
        
        assertTrue(graph.remove("B"));
        assertFalse(graph.vertices().contains("B"));
        assertTrue(graph.targets("A").isEmpty());
        assertTrue(graph.sources("C").isEmpty());
    }
    
}

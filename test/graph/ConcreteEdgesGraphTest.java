/* Copyright (c) 2015-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package graph;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Tests for ConcreteEdgesGraph.
 * 
 * This class runs the GraphInstanceTest tests against ConcreteEdgesGraph, as
 * well as tests for that particular implementation.
 * 
 * Tests against the Graph spec should be in GraphInstanceTest.
 */
public class ConcreteEdgesGraphTest extends GraphInstanceTest {
    
    /*
     * Provide a ConcreteEdgesGraph for tests in GraphInstanceTest.
     */
    @Override public Graph<String> emptyInstance() {
        return new ConcreteEdgesGraph();
    }
    
    /*
     * Testing ConcreteEdgesGraph...
     */
    
    // Testing strategy for ConcreteEdgesGraph.toString()
    //   - Empty graph
    //   - Graph with vertices only
    //   - Graph with vertices and edges
    
    @Test
    public void testToStringEmptyGraph() {
        Graph<String> graph = emptyInstance();
        String result = graph.toString();
        assertTrue("toString should mention vertices", result.contains("0 vertices"));
        assertTrue("toString should mention edges", result.contains("0 edges"));
    }
    
    @Test
    public void testToStringWithVertices() {
        Graph<String> graph = emptyInstance();
        graph.add("A");
        graph.add("B");
        String result = graph.toString();
        assertTrue("toString should show 2 vertices", result.contains("2 vertices"));
        assertTrue("toString should show 0 edges", result.contains("0 edges"));
    }
    
    @Test
    public void testToStringWithEdges() {
        Graph<String> graph = emptyInstance();
        graph.set("A", "B", 5);
        String result = graph.toString();
        assertTrue("toString should contain edge info", result.contains("A") && result.contains("B"));
        assertTrue("toString should contain weight", result.contains("5"));
    }
    
    /*
     * Testing Edge...
     */
    
    // Testing strategy for Edge
    //   Constructor:
    //     - Valid edge with positive weight
    //     - Null source -> exception
    //     - Null target -> exception
    //     - Zero weight -> exception
    //     - Negative weight -> exception
    //   
    //   Getters:
    //     - getSource() returns correct source
    //     - getTarget() returns correct target
    //     - getWeight() returns correct weight
    //   
    //   toString():
    //     - Produces readable format
    
    @Test
    public void testEdgeConstructorValid() {
        Edge edge = new Edge("A", "B", 5);
        assertEquals("A", edge.getSource());
        assertEquals("B", edge.getTarget());
        assertEquals(5, edge.getWeight());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testEdgeConstructorNullSource() {
        new Edge(null, "B", 5);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testEdgeConstructorNullTarget() {
        new Edge("A", null, 5);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testEdgeConstructorZeroWeight() {
        new Edge("A", "B", 0);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testEdgeConstructorNegativeWeight() {
        new Edge("A", "B", -5);
    }
    
    @Test
    public void testEdgeGetSource() {
        Edge edge = new Edge("X", "Y", 10);
        assertEquals("X", edge.getSource());
    }
    
    @Test
    public void testEdgeGetTarget() {
        Edge edge = new Edge("X", "Y", 10);
        assertEquals("Y", edge.getTarget());
    }
    
    @Test
    public void testEdgeGetWeight() {
        Edge edge = new Edge("X", "Y", 10);
        assertEquals(10, edge.getWeight());
    }
    
    @Test
    public void testEdgeToString() {
        Edge edge = new Edge("A", "B", 5);
        String result = edge.toString();
        assertTrue("toString should contain source", result.contains("A"));
        assertTrue("toString should contain target", result.contains("B"));
        assertTrue("toString should contain weight", result.contains("5"));
        assertTrue("toString should contain arrow", result.contains("->"));
    }
    
}

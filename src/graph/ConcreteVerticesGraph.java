package graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * An implementation of Graph.
 * 
 * <p>PS2 instructions: you MUST use the provided rep.
 */
public class ConcreteVerticesGraph implements Graph<String> {
    
    private final List<Vertex> vertices = new ArrayList<>();
    
    // Abstraction function:
    //   AF(vertices) = A weighted directed graph where each Vertex object
    //     represents a vertex in the graph along with all its outgoing edges.
    //     The graph consists of all vertices in the list and all edges stored
    //     within those Vertex objects.
    //
    // Representation invariant:
    //   - vertices != null
    //   - All Vertex objects in vertices are non-null
    //   - No two Vertex objects have the same label
    //   - For every edge in any Vertex, the target vertex exists in vertices
    //
    // Safety from rep exposure:
    //   - vertices is private final
    //   - vertices() returns a new unmodifiable Set
    //   - sources() and targets() return new HashMap instances
    //   - Vertex objects are mutable but not exposed outside this class
    //   - All methods maintain the rep invariant
    
    /**
     * Creates a new empty graph.
     */
    public ConcreteVerticesGraph() {
        checkRep();
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert vertices != null : "vertices must not be null";
        
        Set<String> labels = new HashSet<>();
        for (Vertex v : vertices) {
            assert v != null : "vertex must not be null";
            assert !labels.contains(v.getLabel()) : "no duplicate vertex labels";
            labels.add(v.getLabel());
        }
        
        // Check that all edge targets exist as vertices
        for (Vertex v : vertices) {
            for (String target : v.getTargets().keySet()) {
                assert labels.contains(target) : "edge target must exist as vertex";
            }
        }
    }
    
    /**
     * Find a vertex by its label.
     * 
     * @param label the label to search for
     * @return the Vertex with the given label, or null if not found
     */
    private Vertex findVertex(String label) {
        for (Vertex v : vertices) {
            if (v.getLabel().equals(label)) {
                return v;
            }
        }
        return null;
    }
    
    @Override 
    public boolean add(String vertex) {
        if (findVertex(vertex) != null) {
            return false;
        }
        vertices.add(new Vertex(vertex));
        checkRep();
        return true;
    }
    
    @Override 
    public int set(String source, String target, int weight) {
        // Add vertices if they don't exist
        if (findVertex(source) == null) {
            add(source);
        }
        if (findVertex(target) == null) {
            add(target);
        }
        
        Vertex sourceVertex = findVertex(source);
        int previousWeight = sourceVertex.setEdge(target, weight);
        
        checkRep();
        return previousWeight;
    }
    
    @Override 
    public boolean remove(String vertex) {
        Vertex toRemove = findVertex(vertex);
        if (toRemove == null) {
            return false;
        }
        
        // Remove all edges pointing to this vertex
        for (Vertex v : vertices) {
            v.removeEdge(vertex);
        }
        
        vertices.remove(toRemove);
        checkRep();
        return true;
    }
    
    @Override 
    public Set<String> vertices() {
        Set<String> result = new HashSet<>();
        for (Vertex v : vertices) {
            result.add(v.getLabel());
        }
        return Collections.unmodifiableSet(result);
    }
    
    @Override 
    public Map<String, Integer> sources(String target) {
        Map<String, Integer> result = new HashMap<>();
        for (Vertex v : vertices) {
            Map<String, Integer> targets = v.getTargets();
            if (targets.containsKey(target)) {
                result.put(v.getLabel(), targets.get(target));
            }
        }
        return result;
    }
    
    @Override 
    public Map<String, Integer> targets(String source) {
        Vertex sourceVertex = findVertex(source);
        if (sourceVertex == null) {
            return new HashMap<>();
        }
        return new HashMap<>(sourceVertex.getTargets());
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Graph with ").append(vertices.size()).append(" vertices:\n");
        for (Vertex v : vertices) {
            sb.append("  ").append(v.toString()).append("\n");
        }
        return sb.toString();
    }
    
}

/**
 * Represents a mutable vertex in a graph with its outgoing edges.
 * A vertex has a label and maintains a map of outgoing edges to other vertices.
 * 
 * This class is internal to the rep of ConcreteVerticesGraph.
 */
class Vertex {
    
    private final String label;
    private final Map<String, Integer> targets;
    
    // Abstraction function:
    //   AF(label, targets) = A vertex with label 'label' and outgoing edges
    //     to each vertex in targets.keySet() with weights targets.get(target)
    //
    // Representation invariant:
    //   - label != null
    //   - targets != null
    //   - All weights in targets are positive (> 0)
    //   - No target label is null
    //
    // Safety from rep exposure:
    //   - label is private final and immutable
    //   - targets is private final (though the map itself is mutable)
    //   - getTargets() returns a new HashMap
    //   - All mutator methods maintain the rep invariant
    
    /**
     * Creates a new vertex with the given label and no edges.
     * 
     * @param label the label for this vertex, must not be null
     * @throws IllegalArgumentException if label is null
     */
    public Vertex(String label) {
        if (label == null) {
            throw new IllegalArgumentException("Label must not be null");
        }
        this.label = label;
        this.targets = new HashMap<>();
        checkRep();
    }
    
    /**
     * Check that the representation invariant holds.
     */
    private void checkRep() {
        assert label != null : "label must not be null";
        assert targets != null : "targets must not be null";
        
        for (Map.Entry<String, Integer> entry : targets.entrySet()) {
            assert entry.getKey() != null : "target label must not be null";
            assert entry.getValue() > 0 : "edge weight must be positive";
        }
    }
    
    /**
     * Get the label of this vertex.
     * 
     * @return the vertex label
     */
    public String getLabel() {
        return label;
    }
    
    /**
     * Get all outgoing edges from this vertex.
     * 
     * @return a map from target vertex labels to edge weights
     */
    public Map<String, Integer> getTargets() {
        return new HashMap<>(targets);
    }
    
    /**
     * Add, update, or remove an outgoing edge from this vertex.
     * 
     * @param target the target vertex label
     * @param weight the weight of the edge; if 0, removes the edge
     * @return the previous weight of the edge, or 0 if no such edge existed
     */
    public int setEdge(String target, int weight) {
        Integer previousWeight = targets.get(target);
        int result = (previousWeight == null) ? 0 : previousWeight;
        
        if (weight == 0) {
            targets.remove(target);
        } else {
            targets.put(target, weight);
        }
        
        checkRep();
        return result;
    }
    
    /**
     * Remove an outgoing edge to the specified target.
     * 
     * @param target the target vertex label
     * @return the previous weight of the edge, or 0 if no such edge existed
     */
    public int removeEdge(String target) {
        Integer previousWeight = targets.remove(target);
        checkRep();
        return (previousWeight == null) ? 0 : previousWeight;
    }
    
    @Override
    public String toString() {
        if (targets.isEmpty()) {
            return label + " -> []";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(label).append(" -> [");
        boolean first = true;
        for (Map.Entry<String, Integer> entry : targets.entrySet()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("(").append(entry.getValue()).append(")");
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
    
}

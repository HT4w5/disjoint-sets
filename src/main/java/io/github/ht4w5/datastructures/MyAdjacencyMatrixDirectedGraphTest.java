/* Warning: LLM generated */
package io.github.ht4w5.datastructures;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import static org.testng.Assert.*;

public class MyAdjacencyMatrixDirectedGraphTest {

    private MyAdjacencyMatrixDirectedGraph graph;
    private final int NUM_VERTICES = 5;

    /**
     * Set up the graph before each test method.
     */
    @BeforeMethod
    public void setup() {
        // Initialize a new graph with a fixed number of vertices for each test
        graph = new MyAdjacencyMatrixDirectedGraph(NUM_VERTICES);
    }

    // --- Constructor Test ---

    /**
     * Test the constructor ensures the correct number of vertices is set.
     * Note: Since numVertices_ is private, we'll indirectly test the size
     * by checking the bounds for addEdge and the iteration in adj().
     * This test focuses on the graph object creation itself.
     */
    @Test
    public void testConstructorInitialization() {
        // The setup method already creates a graph of size 5.
        // We can test that all adjacency lists are initially empty.
        for (int i = 0; i < NUM_VERTICES; i++) {
            assertFalse(graph.adj(i).iterator().hasNext(),
                    "Initially, all adjacency lists should be empty for vertex " + i);
        }
    }

    // --- addEdge() Tests ---

    /**
     * Test adding a single directed edge.
     */
    @Test
    public void testAddSingleEdge() {
        graph.addEdge(1, 3);

        // Check adjacency list for the source vertex (1)
        List<Integer> adj1 = (List<Integer>) graph.adj(1);
        assertEquals(adj1.size(), 1, "Vertex 1 should have exactly one adjacent vertex.");
        assertTrue(adj1.contains(3), "Vertex 3 should be adjacent to Vertex 1.");

        // Check adjacency list for the destination vertex (3) - should be empty in a directed graph
        List<Integer> adj3 = (List<Integer>) graph.adj(3);
        assertTrue(adj3.isEmpty(), "Vertex 3's adjacency list should be empty (directed graph).");

        // Check a completely unrelated vertex (0)
        assertTrue(((List<Integer>) graph.adj(0)).isEmpty(), "Vertex 0's adjacency list should be empty.");
    }

    /**
     * Test adding multiple directed edges from the same vertex.
     */
    @Test
    public void testAddMultipleEdgesFromSameVertex() {
        graph.addEdge(0, 1);
        graph.addEdge(0, 3);
        graph.addEdge(0, 4);

        List<Integer> expected = Arrays.asList(1, 3, 4);
        List<Integer> actual = new LinkedList<>();
        graph.adj(0).forEach(actual::add); // Use forEach to populate the list

        // Use standard List assertion for convenience
        assertEquals(actual.size(), expected.size(), "Vertex 0 should have the correct number of adjacent vertices.");
        assertTrue(actual.containsAll(expected) && expected.containsAll(actual),
                "Adjacency list for vertex 0 should match expected vertices.");
    }

    /**
     * Test adding multiple edges across different vertices.
     */
    @Test
    public void testAddMultipleEdges() {
        graph.addEdge(0, 1);
        graph.addEdge(2, 4);
        graph.addEdge(1, 0); // A reverse edge

        // Check vertex 0
        assertEquals(((List<Integer>) graph.adj(0)).size(), 1);
        assertTrue(((List<Integer>) graph.adj(0)).contains(1));

        // Check vertex 1
        assertEquals(((List<Integer>) graph.adj(1)).size(), 1);
        assertTrue(((List<Integer>) graph.adj(1)).contains(0));

        // Check vertex 2
        assertEquals(((List<Integer>) graph.adj(2)).size(), 1);
        assertTrue(((List<Integer>) graph.adj(2)).contains(4));

        // Check vertex 3 (should be empty)
        assertTrue(((List<Integer>) graph.adj(3)).isEmpty());
    }

    // --- adj() Tests ---

    /**
     * Test that adj() returns an empty Iterable for a vertex with no outgoing edges.
     */
    @Test
    public void testAdjForNoOutgoingEdges() {
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        // Test vertex 3, which has incoming, but no outgoing edges (in this simple setup)
        assertTrue(((List<Integer>) graph.adj(3)).isEmpty(), "adj() should return empty for vertex 3.");
        // Test vertex 4, which has no edges at all
        assertTrue(((List<Integer>) graph.adj(4)).isEmpty(), "adj() should return empty for vertex 4.");
    }

    /**
     * Test that the vertices returned by adj() are correct.
     */
    @Test
    public void testAdjListContent() {
        graph.addEdge(0, 4);
        graph.addEdge(0, 1);
        graph.addEdge(0, 3);

        // The implementation iterates from i=0 to numVertices_-1,
        // so the order should be 1, 3, 4.
        List<Integer> expectedOrder = Arrays.asList(1, 3, 4);

        List<Integer> actual = new LinkedList<>();
        for (int neighbor : graph.adj(0)) {
            actual.add(neighbor);
        }

        // Test the content (and implicitly the iteration order)
        assertEquals(actual, expectedOrder, "The adjacency list should contain the correct vertices in index order.");
    }
}
/* Warning: LLM generated */
package io.github.ht4w5.datastructures;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static org.testng.Assert.*;

/**
 * Unit tests for the MyDFSPaths class using TestNG.
 * * Note: Since DFS path is non-unique, the path is verified against the
 * expected path based on the adjacency list ordering in SimpleGraph.
 * (0 -> [1, 2], 1 -> [0, 3], 2 -> [0, 4], 4 -> [2, 5])
 * Expected path to 5 from 0: [0, 1, 3] (DFS finishes here), then [0, 2, 4, 5] is not reached
 * from 0.
 * Wait, the SimpleGraph uses: 0-1, 0-2, 1-3, 2-4, 4-5.
 * DFS Trace (assuming adjacency is returned in the order added: 0=[1, 2]):
 * 1. dfs(0): marked[0]=T. Neighbor 1.
 * 2. dfs(1): marked[1]=T. edgeTo[1]=0. Neighbor 3.
 * 3. dfs(3): marked[3]=T. edgeTo[3]=1. Return.
 * 4. Back to dfs(1). Loop finishes. Return.
 * 5. Back to dfs(0). Neighbor 2.
 * 6. dfs(2): marked[2]=T. edgeTo[2]=0. Neighbor 4.
 * 7. dfs(4): marked[4]=T. edgeTo[4]=2. Neighbor 5.
 * 8. dfs(5): marked[5]=T. edgeTo[5]=4. Return.
 * * Reachable vertices: {0, 1, 2, 3, 4, 5}.
 * Paths:
 * Path to 3: [0, 1, 3]
 * Path to 5: [0, 2, 4, 5] (This is the path recorded by edgeTo_)
 */
public class MyDFSPathsTest {

    private MyGraph connectedGraph;
    private MyDFSPaths connectedDFS;

    private MyGraph disconnectedGraph;
    private MyDFSPaths disconnectedDFS;

    private final int SOURCE_VERTEX = 0;

    @BeforeMethod
    public void setUp() {
        // Setup for a fully connected component (6 vertices: 0-5)
        connectedGraph = new MyAdjacencyMatrixUndirectedGraph(6);
        connectedGraph.addEdge(0, 1);
        connectedGraph.addEdge(0, 2);
        connectedGraph.addEdge(1, 3);
        connectedGraph.addEdge(2, 4);
        connectedGraph.addEdge(4, 5);
        connectedDFS = new MyDFSPaths(connectedGraph, SOURCE_VERTEX);

        // Setup for a graph with an unreachable component (5 vertices: 0-4)
        disconnectedGraph = new MyAdjacencyMatrixUndirectedGraph(5);
        disconnectedGraph.addEdge(0, 1);
        disconnectedGraph.addEdge(1, 2);
        disconnectedGraph.addEdge(3, 4);
        disconnectedDFS = new MyDFSPaths(disconnectedGraph, SOURCE_VERTEX);
    }

    /**
     * Data provider for testing reachable vertices and their expected paths.
     */
    @DataProvider(name = "reachablePaths")
    public Object[][] reachablePathsData() {
        // Target Vertex, Expected Path (based on SimpleGraph's adjacency order)
        return new Object[][]{
                {0, Arrays.asList(0)},         // Path to self
                {1, Arrays.asList(0, 1)},      // Simple path
                {3, Arrays.asList(0, 1, 3)},   // Deepest in one branch
                {2, Arrays.asList(0, 2)},      // Path in another branch
                {5, Arrays.asList(0, 2, 4, 5)} // Deepest in the second branch
        };
    }

    /**
     * Data provider for testing unreachable vertices.
     */
    @DataProvider(name = "unreachableVertices")
    public Object[][] unreachableVerticesData() {
        // Target Vertex (3 and 4 are disconnected from source 0 in this graph)
        return new Object[][]{
                {3},
                {4}
        };
    }

    // --- Tests for hasPathTo ---

    @Test(dataProvider = "reachablePaths", groups = {"reachability"})
    public void testHasPathTo_Reachable(int target, List<Integer> expectedPath) {
        assertTrue(connectedDFS.hasPathTo(target),
                "Should have a path from source " + SOURCE_VERTEX + " to vertex " + target);
    }

    @Test(dataProvider = "unreachableVertices", groups = {"reachability"})
    public void testHasPathTo_Unreachable(int target) {
        assertFalse(disconnectedDFS.hasPathTo(target),
                "Should NOT have a path from source " + SOURCE_VERTEX + " to vertex " + target);
    }

    // --- Tests for pathTo ---

    @Test(dataProvider = "reachablePaths", groups = {"pathContents"})
    public void testPathTo_ContentAndOrder(int target, List<Integer> expectedPath) {
        Iterable<Integer> pathIterable = connectedDFS.pathTo(target);
        assertNotNull(pathIterable, "Path to " + target + " should not be null.");

        List<Integer> actualPath = StreamSupport.stream(pathIterable.spliterator(), false)
                .collect(Collectors.toList());

        assertEquals(actualPath, expectedPath,
                "Path to " + target + " is incorrect or in the wrong order.");
        assertEquals((int) actualPath.get(0), SOURCE_VERTEX, "Path must start at source.");
        assertEquals((int) actualPath.get(actualPath.size() - 1), target, "Path must end at " +
                "target.");
    }

    @Test(dataProvider = "unreachableVertices", groups = {"pathContents"})
    public void testPathTo_UnreachableIsNull(int target) {
        assertNull(disconnectedDFS.pathTo(target),
                "Path to unreachable vertex " + target + " must be null.");
    }

    @Test(groups = {"edgeCases"})
    public void testPathTo_SingleVertexGraph() {
        MyGraph singleVertexGraph = new MyAdjacencyMatrixUndirectedGraph(1);
        MyDFSPaths singleDFS = new MyDFSPaths(singleVertexGraph, 0);

        assertTrue(singleDFS.hasPathTo(0));
        assertEquals(StreamSupport.stream(singleDFS.pathTo(0).spliterator(), false).collect(Collectors.toList()),
                Collections.singletonList(0));
    }

    @Test(groups = {"edgeCases"})
    public void testPathTo_MultipleComponentsOnlySourceReachable() {
        // Graph 0-1. Source 0. Vertices 2, 3 are isolated.
        MyGraph g = new MyAdjacencyMatrixUndirectedGraph(4);
        g.addEdge(0, 1);

        MyDFSPaths dfs = new MyDFSPaths(g, 0);

        // Check reachable
        assertTrue(dfs.hasPathTo(0));
        assertTrue(dfs.hasPathTo(1));
        assertFalse(dfs.hasPathTo(2));
        assertFalse(dfs.hasPathTo(3));

        // Check path contents
        assertEquals(StreamSupport.stream(dfs.pathTo(1).spliterator(), false).collect(Collectors.toList()),
                Arrays.asList(0, 1));
        assertNull(dfs.pathTo(2));
    }
}

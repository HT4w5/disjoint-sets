package io.github.ht4w5.datastructures;


import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import static org.testng.Assert.*;
import static org.testng.Assert.assertEquals;

public class MyBFSPathsTest {
    private MyGraph ringGraph;
    private MyPaths ringPaths;

    private MyGraph meshGraph;
    private MyPaths meshPaths;

    private final int SOURCE_VERTEX = 0;

    @BeforeMethod
    public void setUp() {
        // Setup for a ring graph
        ringGraph = new MyAdjacencyMatrixUndirectedGraph(8);
        ringGraph.addEdge(0, 1);
        ringGraph.addEdge(1, 2);
        ringGraph.addEdge(2, 3);
        ringGraph.addEdge(3, 4);
        ringGraph.addEdge(4, 5);
        ringGraph.addEdge(5, 0);
        ringGraph.addEdge(6, 7);
        ringPaths = new MyBFSPaths(ringGraph, SOURCE_VERTEX);

        // Setup for a mesh graph
        /*
         * (0)---(1)---(2)---(3)
         *     /     /     /
         * (4)---(5)---(6)---(7)
         *     /     /     /
         * (8)---(9)---(10)--(11)
         *
         * (0)---(9)
         * (2)---(11)
         * (12)---(13)
         */
        meshGraph = new MyAdjacencyMatrixUndirectedGraph(14);
        meshGraph.addEdge(0, 1);
        meshGraph.addEdge(1, 2);
        meshGraph.addEdge(2, 3);

        meshGraph.addEdge(4, 5);
        meshGraph.addEdge(5, 6);
        meshGraph.addEdge(6, 7);

        meshGraph.addEdge(8, 9);
        meshGraph.addEdge(9, 10);
        meshGraph.addEdge(10, 11);

        meshGraph.addEdge(1, 4);
        meshGraph.addEdge(2, 5);
        meshGraph.addEdge(3, 6);
        meshGraph.addEdge(0, 9);

        meshGraph.addEdge(5, 8);
        meshGraph.addEdge(6, 9);
        meshGraph.addEdge(7, 10);
        meshGraph.addEdge(2, 11);
        meshPaths = new MyBFSPaths(meshGraph, SOURCE_VERTEX);
    }

    @DataProvider(name = "ringPaths")
    public Object[][] ringPathsData() {
        // Target Vertex, Expected Path
        return new Object[][]{
                {0, Arrays.asList(0)},
                {1, Arrays.asList(0, 1)},
                {2, Arrays.asList(0, 1, 2)},
                {4, Arrays.asList(0, 5, 4)},
                {5, Arrays.asList(0, 5)},
        };
    }

    @DataProvider(name = "ringUnreachable")
    public Object[][] ringUnreachableData() {
        // Target Vertex
        return new Object[][]{
                {6},
                {7},
        };
    }

    @Test(dataProvider = "ringPaths", groups = {"hasPathTo"})
    public void testRingHasPathToReachable(int tgt, List<Integer> expectedPath) {
        assertTrue(ringPaths.hasPathTo(tgt),
                "Should have a path from source " + SOURCE_VERTEX + " to vertex " + tgt);
    }

    @Test(dataProvider = "ringUnreachable", groups = {"hasPathTo"})
    public void testRingHasPathToUnreachable(int tgt) {
        assertFalse(ringPaths.hasPathTo(tgt),
                "Should NOT have a path from source " + SOURCE_VERTEX + " to vertex " + tgt);
    }

    @Test(dataProvider = "ringPaths", groups = {"pathTo"})
    public void testRingPathTo(int target, List<Integer> expectedPath) {
        Iterable<Integer> pathIterable = ringPaths.pathTo(target);
        assertNotNull(pathIterable, "Path to " + target + " should not be null.");

        List<Integer> actualPath = StreamSupport.stream(pathIterable.spliterator(), false)
                .collect(Collectors.toList());

        assertEquals(actualPath, expectedPath,
                "Path to " + target + " is incorrect or in the wrong order.");
        assertEquals((int) actualPath.get(0), SOURCE_VERTEX, "Path must start at source.");
        assertEquals((int) actualPath.get(actualPath.size() - 1), target, "Path must end at " +
                "target.");
    }

}

package io.github.ht4w5.datastructures;

import java.util.LinkedList;

public class MyAdjacencyMatrixUndirectedGraph implements MyGraph {
    /**
     * Add an edge between vertex v and w
     *
     * @param v first vertex
     * @param w second vertex
     */
    public void addEdge(int v, int w) {
        adjMat_[v][w] = true;
        adjMat_[w][v] = true;
    }

    /**
     * Get an Iterable containing all vertices adjacent to {@code v}
     *
     * @param v vertex
     * @return Iterable
     */
    public Iterable<Integer> adj(int v) {
        LinkedList<Integer> result = new LinkedList<>();
        var adjList = adjMat_[v];
        for (int i = 0; i < numVertices_; ++i) {
            if (adjList[i]) {
                result.add(i);
            }
        }
        return result;
    }

    public int size() {
        return numVertices_;
    }

    public MyAdjacencyMatrixUndirectedGraph(int v) {
        adjMat_ = new boolean[v][v];
        numVertices_ = v;
    }

    // Private members
    private final boolean[][] adjMat_;
    private final int numVertices_;
}

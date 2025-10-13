package io.github.ht4w5.datastructures;

public interface MyGraph {
    /**
     * Add an edge from vertex v to w
     *
     * @param v first vertex
     * @param w second vertex
     */
    public void addEdge(int v, int w);

    /**
     * Get an Iterable containing all vertices adjacent to {@code v}
     *
     * @param v vertex
     * @return Iterable
     */
    public Iterable<Integer> adj(int v);

    public int size();
}

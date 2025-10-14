package io.github.ht4w5.datastructures;

import java.util.*;

public class MyBFSPaths implements MyPaths {
    public boolean hasPathTo(int v) {
        return marked_[v];
    }

    public Iterable<Integer> pathTo(int v) {
        if (!hasPathTo(v)) {
            return null;
        }
        List<Integer> path = new ArrayList<>();
        for (int x = v; x != src_; x = edgeTo_[x]) {
            path.add(x);
        }
        path.add(src_);
        Collections.reverse(path);
        return path;
    }

    public MyBFSPaths(MyGraph g, int src) {
        marked_ = new boolean[g.size()];
        edgeTo_ = new int[g.size()];
        src_ = src;
        bfs(g, src);
    }

    // Private members
    private boolean[] marked_;
    private int[] edgeTo_;
    private int src_;

    private void bfs(MyGraph g, int src) {
        Queue<Integer> fringe = new LinkedList<>();
        fringe.add(src);
        marked_[src] = true;
        while (!fringe.isEmpty()) {
            int v = fringe.remove();
            for (int w : g.adj(v)) {
                if (!marked_[w]) {
                    fringe.add(w);
                    marked_[w] = true;
                    edgeTo_[w] = v;
                }
            }
        }
    }
}

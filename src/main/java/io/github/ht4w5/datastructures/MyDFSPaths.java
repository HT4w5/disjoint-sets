package io.github.ht4w5.datastructures;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MyDFSPaths implements MyPaths {
    // Public interface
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

    public MyDFSPaths(MyGraph g, int src) {
        marked_ = new boolean[g.size()];
        edgeTo_ = new int[g.size()];
        src_ = src;
        dfs(g, src);
    }

    // Private members
    private boolean[] marked_;
    private int[] edgeTo_;
    private int src_;

    private void dfs(MyGraph g, int v) {
        marked_[v] = true;
        for (int w : g.adj(v)) {
            if (!marked_[w]) {
                edgeTo_[w] = v;
                dfs(g, w);
            }
        }
    }
}

package io.github.ht4w5.datastructures;

import java.util.Arrays;
import java.util.List;
import java.util.LinkedList;

/**
 * The disjoint sets datastructure.
 */
public class MyDisjointSets {
    // Public interface
    public MyDisjointSets(int n) {
        parents_ = new int[n];
        // Populate parents array
        Arrays.fill(parents_, -1);
    }

    public void connect(int a, int b) {
        int aRoot = findRoot(a);
        int bRoot = findRoot(b);

        // Link root of smaller tree to larger tree
        int aTreeWeight = -parents_[aRoot];
        int bTreeWeight = -parents_[bRoot];

        if (aTreeWeight > bTreeWeight) {
            parents_[aRoot] += parents_[bRoot];
            parents_[bRoot] = aRoot;
        } else {
            parents_[bRoot] += parents_[aRoot];
            parents_[aRoot] = bRoot;
        }
    }

    public boolean isConnected(int a, int b) {
        return findRoot(a) == findRoot(b);
    }

    // Private members
    private int[] parents_;

    // Private methods
    private int findRoot(int idx) {
        List<Integer> nodesToBeCompressed = new LinkedList<>();
        while (parents_[idx] >= 0) {
            nodesToBeCompressed.addLast(idx);
            idx = parents_[idx];
        }

        for (int node : nodesToBeCompressed) {
            parents_[node] = idx;
        }
        return idx;
    }
}

package io.github.ht4w5.datastructures;

import java.util.Arrays;

/**
 * The disjoint sets datastructure.
 */
public class DisjointSets {
    // Public interface
    public DisjointSets(int n) {
        parents_ = new int[n];
        // Populate parents array
        Arrays.fill(parents_, -1);
    }

    public void connect(int a, int b) {
        int aRoot = findRoot(a);
        int bRoot = findRoot(b);

        parents_[bRoot] = aRoot;
    }

    public boolean isConnected(int a, int b) {
        return findRoot(a) == findRoot(b);
    }

    // Private members
    private int[] parents_;

    // Private methods
    private int findRoot(int idx) {
        while(parents_[idx] >= 0) {
            idx = parents_[idx];
        }
        return idx;
    }
}

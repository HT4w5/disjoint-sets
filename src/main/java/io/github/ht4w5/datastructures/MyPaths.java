package io.github.ht4w5.datastructures;

public interface MyPaths {
    boolean hasPathTo(int v);

    Iterable<Integer> pathTo(int v);
}

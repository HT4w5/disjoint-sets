package io.github.ht4w5.datastructures;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class DisjointSetsTest {
    @Test
    public void simpleDSTest() {
        var ds = new DisjointSets(3);
        // No connected nodes yet
        assertFalse(ds.isConnected(0, 1));
        assertFalse(ds.isConnected(1, 2));
        assertFalse(ds.isConnected(2, 0));

        // Connect 0,1
        ds.connect(0, 1);
        assertTrue(ds.isConnected(0, 1));
        assertFalse(ds.isConnected(1, 2));
        assertFalse(ds.isConnected(2, 0));

        // Connect 1,2
        ds.connect(1, 2);
        assertTrue(ds.isConnected(0, 1));
        assertTrue(ds.isConnected(1, 2));
        assertTrue(ds.isConnected(2, 0));
    }

    @Test
    public void largeDSTest() {
        // Size: 7
        // 0-1-2-4
        // 3-5
        // 6

        var ds = new DisjointSets(7);

        ds.connect(0, 1);
        ds.connect(1, 2);
        ds.connect(2, 4);
        ds.connect(3, 5);

        var grp1 = new int[]{0, 1, 2, 4};

        for (int a : grp1) {
            for (int b : grp1) {
                if (a == b) {
                    continue;
                }
                assertTrue(ds.isConnected(a, b));
            }
        }

        assertTrue(ds.isConnected(3, 5));

        var grp2 = new int[]{3, 5};

        for (int a : grp1) {
            for (int b : grp2) {
                assertFalse(ds.isConnected(a, b));
            }
        }

        for (int a : grp1) {
            assertFalse(ds.isConnected(a, 6));
        }
        for (int a : grp2) {
            assertFalse(ds.isConnected(a, 6));
        }
    }
}

package io.github.ht4w5.datastructures;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class MyDisjointSetsTest {
    @Test
    public void simpleDSTest() {
        var ds = new MyDisjointSets(3);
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

        var ds = new MyDisjointSets(7);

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

    @Test
    /**
     * Size: 16
     * 0
     * ├── 1
     * │   ├── 5
     * │   │   ├── 11
     * │   │   │   └── 15
     * │   │   └── 12
     * │   ├── 6
     * │   │   └── 13
     * │   └── 7
     * ├── 2
     * │   ├── 8
     * │   │   └── 14
     * │   └── 9
     * ├── 3
     * │   └── 10
     * └── 4
     */
    public void multiLayerSingleTreeDSTest() {


        var ds = new MyDisjointSets(16);

        ds.connect(1, 0);
        ds.connect(0, 2);
        ds.connect(0, 3);
        ds.connect(0, 4);

        ds.connect(1, 5);
        ds.connect(1, 6);
        ds.connect(1, 7);

        ds.connect(2, 8);
        ds.connect(2, 9);

        ds.connect(3, 10);

        ds.connect(5, 11);
        ds.connect(5, 12);

        ds.connect(6, 13);

        ds.connect(8, 14);

        ds.connect(11, 15);

        for (int i = 0; i < 16; ++i) {
            for (int j = 0; j < 16; ++j) {
                if (i == j) {
                    continue;
                }

                assertTrue(ds.isConnected(i, j));
            }
        }
    }

    @Test
    /**
     * Size: 16
     * 0
     * │   1
     * │   ├── 5
     * │   │   ├── 11
     * │   │   │   └── 15
     * │   │   └── 12
     * │   ├── 6
     * │   │   └── 13
     * │   └── 7
     * ├── 2
     * │   ├── 8
     * │   │   └── 14
     * │   └── 9
     * ├── 3
     * │   └── 10
     * └── 4
     */
    public void multiLayerDoubleTreeDSTest() {


        var ds = new MyDisjointSets(16);

        ds.connect(0, 2);
        ds.connect(0, 3);
        ds.connect(0, 4);

        ds.connect(1, 5);
        ds.connect(1, 6);
        ds.connect(1, 7);

        ds.connect(2, 8);
        ds.connect(2, 9);

        ds.connect(3, 10);

        ds.connect(5, 11);
        ds.connect(5, 12);

        ds.connect(6, 13);

        ds.connect(8, 14);

        ds.connect(11, 15);

        var grp1 = new int[]{1, 5, 6, 7, 11, 12, 13, 15};
        var grp2 = new int[]{0, 2, 3, 4, 8, 9, 10, 14};

        for (int a : grp1) {
            for (int b : grp1) {
                if (a == b) {
                    continue;
                }
                assertTrue(ds.isConnected(a, b));
            }
        }

        for (int a : grp2) {
            for (int b : grp2) {
                if (a == b) {
                    continue;
                }
                assertTrue(ds.isConnected(a, b));
            }
        }

        for (int a : grp1) {
            for (int b : grp2) {
                assertFalse(ds.isConnected(a, b));
            }
        }
    }
}

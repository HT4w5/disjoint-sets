package io.github.ht4w5.datastructures;

import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class DisjointSetsTest {
    @Test
    public void simpleDSTest() {
        var ds = new DisjointSets(3);
        // No connected nodes yet
        assertFalse(ds.isConnected(0,1));
        assertFalse(ds.isConnected(1,2));
        assertFalse(ds.isConnected(2,0));

        // Connect 0,1
        ds.connect(0,1);
        assertTrue(ds.isConnected(0,1));
        assertFalse(ds.isConnected(1,2));
        assertFalse(ds.isConnected(2,0));

        // Connect 1,2
        ds.connect(1,2);
        assertTrue(ds.isConnected(0,1));
        assertTrue(ds.isConnected(1,2));
        assertTrue(ds.isConnected(2,0));
    }
}

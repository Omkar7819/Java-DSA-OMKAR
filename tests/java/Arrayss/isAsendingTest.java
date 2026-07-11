package Arrayss;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class isAsendingTest {

    @Test
    void returnsTrueForAscendingArray() {
        assertTrue(isAsending.isAsendingg(new int[] {1, 2, 3, 4, 5}));
    }

    @Test
    void returnsTrueForEqualElements() {
        assertTrue(isAsending.isAsendingg(new int[] {2, 2, 2}));
    }

    @Test
    void returnsTrueForSingleElement() {
        assertTrue(isAsending.isAsendingg(new int[] {42}));
    }

    @Test
    void returnsFalseForDescendingArray() {
        assertFalse(isAsending.isAsendingg(new int[] {5, 4, 3}));
    }

    @Test
    void returnsFalseForUnsortedArray() {
        assertFalse(isAsending.isAsendingg(new int[] {1, 3, 2, 4}));
    }
}

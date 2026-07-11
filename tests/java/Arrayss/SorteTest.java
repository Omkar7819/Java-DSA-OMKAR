package Arrayss;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SorteTest {

    @Test
    void sortsUnorderedArray() {
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, Sorte.Sortes(new int[] {5, 3, 1, 4, 2}));
    }

    @Test
    void alreadySortedArrayStaysSorted() {
        assertArrayEquals(new int[] {1, 2, 3}, Sorte.Sortes(new int[] {1, 2, 3}));
    }

    @Test
    void handlesDuplicatesAndNegatives() {
        assertArrayEquals(new int[] {-3, -1, 2, 2, 5}, Sorte.Sortes(new int[] {2, -1, 5, -3, 2}));
    }

    @Test
    void singleElementIsUnchanged() {
        assertArrayEquals(new int[] {9}, Sorte.Sortes(new int[] {9}));
    }
}

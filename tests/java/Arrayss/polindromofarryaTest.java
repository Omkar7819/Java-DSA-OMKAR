package Arrayss;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class polindromofarryaTest {

    @Test
    void oddLengthPalindrome() {
        assertTrue(polindromofarrya.polinamial(new int[] {1, 2, 3, 2, 1}));
    }

    @Test
    void evenLengthPalindrome() {
        assertTrue(polindromofarrya.polinamial(new int[] {1, 2, 2, 1}));
    }

    @Test
    void singleElementIsPalindrome() {
        assertTrue(polindromofarrya.polinamial(new int[] {7}));
    }

    @Test
    void nonPalindromeReturnsFalse() {
        assertFalse(polindromofarrya.polinamial(new int[] {1, 2, 3, 4}));
    }
}

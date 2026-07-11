package Arrayss;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class linearbinarysearchTest {

    @Test
    void linearSearchFindsElement() {
        assertEquals(2, linearbinarysearch.linearSearch(new int[] {10, 20, 30, 40}, 30));
    }

    @Test
    void linearSearchReturnsMinusOneWhenAbsent() {
        assertEquals(-1, linearbinarysearch.linearSearch(new int[] {10, 20, 30}, 99));
    }

    @Test
    void binarySearchFindsElement() {
        assertEquals(3, linearbinarysearch.binarySearch(new int[] {1, 3, 5, 7, 9}, 7));
    }

    @Test
    void binarySearchFindsFirstAndLast() {
        int[] arr = {1, 3, 5, 7, 9};
        assertEquals(0, linearbinarysearch.binarySearch(arr, 1));
        assertEquals(4, linearbinarysearch.binarySearch(arr, 9));
    }

    @Test
    void binarySearchReturnsMinusOneWhenAbsent() {
        assertEquals(-1, linearbinarysearch.binarySearch(new int[] {1, 3, 5, 7, 9}, 4));
    }
}

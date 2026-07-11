package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class LinkedListTest {

    @Test
    void insertAppendsToEmptyList() {
        LinkedList list = new LinkedList();
        list.insert(10);
        assertArrayEquals(new int[] {10}, LLTestUtil.toArray(list.head));
    }

    @Test
    void insertAppendsAtEndInOrder() {
        LinkedList list = new LinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        assertArrayEquals(new int[] {1, 2, 3}, LLTestUtil.toArray(list.head));
    }

    @Test
    void insertAtFirstPosition() {
        LinkedList list = new LinkedList();
        list.insert(2);
        list.insert(3);
        list.insert(1, 1);
        assertArrayEquals(new int[] {1, 2, 3}, LLTestUtil.toArray(list.head));
    }

    @Test
    void insertAtMiddlePosition() {
        LinkedList list = new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(40);
        list.insert(30, 3);
        assertArrayEquals(new int[] {10, 20, 30, 40}, LLTestUtil.toArray(list.head));
    }

    @Test
    void insertAtInvalidPositionLeavesListUnchanged() {
        LinkedList list = new LinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(99, 10);
        assertArrayEquals(new int[] {1, 2}, LLTestUtil.toArray(list.head));
    }

    @Test
    void deleteFirstNode() {
        LinkedList list = new LinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.delete(1);
        assertArrayEquals(new int[] {2, 3}, LLTestUtil.toArray(list.head));
    }

    @Test
    void deleteMiddleNode() {
        LinkedList list = new LinkedList();
        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.delete(2);
        assertArrayEquals(new int[] {1, 3}, LLTestUtil.toArray(list.head));
    }

    @Test
    void deleteAtInvalidPositionLeavesListUnchanged() {
        LinkedList list = new LinkedList();
        list.insert(1);
        list.insert(2);
        list.delete(9);
        assertArrayEquals(new int[] {1, 2}, LLTestUtil.toArray(list.head));
    }

    @Test
    void headIsNullForEmptyList() {
        LinkedList list = new LinkedList();
        assertNull(list.head);
        assertEquals(0, LLTestUtil.length(list.head));
    }
}

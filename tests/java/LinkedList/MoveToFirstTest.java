package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class MoveToFirstTest {

    @Test
    void movesLastNodeToFront() {
        Node head = LLTestUtil.build(1, 2, 3, 4);
        Node result = MoveToFirst.solution(head);
        assertArrayEquals(new int[] {4, 1, 2, 3}, LLTestUtil.toArray(result));
    }

    @Test
    void singleNodeIsUnchanged() {
        Node head = LLTestUtil.build(9);
        Node result = MoveToFirst.solution(head);
        assertArrayEquals(new int[] {9}, LLTestUtil.toArray(result));
    }

    @Test
    void emptyListReturnsNull() {
        assertNull(MoveToFirst.solution(null));
    }
}

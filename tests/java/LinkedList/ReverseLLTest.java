package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ReverseLLTest {

    @Test
    void reversesMultipleNodes() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        Node reversed = ReverseLL.solution(head);
        assertArrayEquals(new int[] {5, 4, 3, 2, 1}, LLTestUtil.toArray(reversed));
    }

    @Test
    void reversesSingleNode() {
        Node head = LLTestUtil.build(42);
        Node reversed = ReverseLL.solution(head);
        assertArrayEquals(new int[] {42}, LLTestUtil.toArray(reversed));
    }

    @Test
    void reversesEmptyListToNull() {
        assertNull(ReverseLL.solution(null));
    }
}

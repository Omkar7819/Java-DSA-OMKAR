package LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class FindKthNodeTest {

    @Test
    void returnsFirstNodeForK1() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertEquals(1, FindKthNode.solution(head, 1).data);
    }

    @Test
    void returnsKthNodeFromStart() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertEquals(3, FindKthNode.solution(head, 3).data);
    }

    @Test
    void returnsLastNode() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertEquals(5, FindKthNode.solution(head, 5).data);
    }

    @Test
    void returnsNullWhenKExceedsLength() {
        Node head = LLTestUtil.build(1, 2, 3);
        assertNull(FindKthNode.solution(head, 6));
    }
}

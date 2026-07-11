package LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class MiddleNodeTest {

    @Test
    void middleOfOddLengthList() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertEquals(3, MiddleNode.solution(head).data);
    }

    @Test
    void middleOfEvenLengthListIsSecondMiddle() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5, 6);
        assertEquals(4, MiddleNode.solution(head).data);
    }

    @Test
    void middleOfSingleNode() {
        Node head = LLTestUtil.build(7);
        assertEquals(7, MiddleNode.solution(head).data);
    }

    @Test
    void middleOfEmptyListIsNull() {
        assertNull(MiddleNode.solution(null));
    }
}

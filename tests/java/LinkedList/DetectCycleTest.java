package LinkedList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DetectCycleTest {

    @Test
    void detectsNoCycleInLinearList() {
        Node head = LLTestUtil.build(1, 2, 3, 4);
        assertFalse(DetectCycle.solution(head));
    }

    @Test
    void detectsCycle() {
        Node head = new Node(1);
        head.link = new Node(2);
        head.link.link = new Node(3);
        head.link.link.link = new Node(4);
        head.link.link.link.link = head.link; // 4 -> 2 (cycle)
        assertTrue(DetectCycle.solution(head));
    }

    @Test
    void detectsSelfCycle() {
        Node head = new Node(1);
        head.link = head;
        assertTrue(DetectCycle.solution(head));
    }

    @Test
    void emptyListHasNoCycle() {
        assertFalse(DetectCycle.solution(null));
    }
}

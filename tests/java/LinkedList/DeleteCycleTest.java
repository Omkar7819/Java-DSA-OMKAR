package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class DeleteCycleTest {

    @Test
    void removesCycleAndKeepsAllNodes() {
        Node head = new Node(1);
        head.link = new Node(2);
        head.link.link = new Node(3);
        head.link.link.link = new Node(4);
        head.link.link.link.link = new Node(5);
        head.link.link.link.link.link = head.link.link; // 5 -> 3

        Node result = DeleteCycle.solution1(head);

        assertFalse(DetectCycle.solution(result));
        assertArrayEquals(new int[] {1, 2, 3, 4, 5}, LLTestUtil.toArray(result));
    }

    @Test
    void leavesLinearListUnchanged() {
        Node head = LLTestUtil.build(1, 2, 3, 4);
        Node result = DeleteCycle.solution1(head);
        assertFalse(DetectCycle.solution(result));
        assertArrayEquals(new int[] {1, 2, 3, 4}, LLTestUtil.toArray(result));
    }
}

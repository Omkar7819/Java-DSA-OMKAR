package LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

class StartingNodeCycleTest {

    private Node listWithCycle() {
        Node head = new Node(1);
        head.link = new Node(2);
        head.link.link = new Node(3);
        head.link.link.link = new Node(4);
        head.link.link.link.link = new Node(5);
        head.link.link.link.link.link = head.link.link; // 5 -> 3
        return head;
    }

    @Test
    void solution1FindsCycleStart() {
        Node head = listWithCycle();
        Node start = StartingNodeCycle.solution1(head);
        assertEquals(3, start.data);
        assertSame(head.link.link, start);
    }

    @Test
    void solution2FindsCycleStart() {
        Node head = listWithCycle();
        Node start = StartingNodeCycle.solution2(head);
        assertEquals(3, start.data);
        assertSame(head.link.link, start);
    }

    @Test
    void solution1ReturnsNullForLinearList() {
        assertNull(StartingNodeCycle.solution1(LLTestUtil.build(1, 2, 3)));
    }

    @Test
    void solution2ReturnsNullForLinearList() {
        assertNull(StartingNodeCycle.solution2(LLTestUtil.build(1, 2, 3)));
    }
}

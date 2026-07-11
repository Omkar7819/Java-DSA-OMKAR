package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ReverseSizeOfKTest {

    @Test
    void reversesInGroupsWithPartialLastGroup() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5, 6, 7, 8);
        Node result = ReverseSizeOfK.solution(head, 3);
        assertArrayEquals(new int[] {3, 2, 1, 6, 5, 4, 7, 8}, LLTestUtil.toArray(result));
    }

    @Test
    void reversesWhenLengthIsMultipleOfK() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5, 6);
        Node result = ReverseSizeOfK.solution(head, 3);
        assertArrayEquals(new int[] {3, 2, 1, 6, 5, 4}, LLTestUtil.toArray(result));
    }

    @Test
    void reversesWholeListWhenKEqualsLength() {
        Node head = LLTestUtil.build(1, 2, 3, 4);
        Node result = ReverseSizeOfK.solution(head, 4);
        assertArrayEquals(new int[] {4, 3, 2, 1}, LLTestUtil.toArray(result));
    }

    @Test
    void kOfOneLeavesListUnchanged() {
        Node head = LLTestUtil.build(1, 2, 3);
        Node result = ReverseSizeOfK.solution(head, 1);
        assertArrayEquals(new int[] {1, 2, 3}, LLTestUtil.toArray(result));
    }

    @Test
    void getKthNodeReturnsKthNode() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertEquals(3, ReverseSizeOfK.getKthNode(head, 3).data);
    }

    @Test
    void getKthNodeReturnsNullWhenTooFar() {
        Node head = LLTestUtil.build(1, 2);
        assertNull(ReverseSizeOfK.getKthNode(head, 5));
    }
}

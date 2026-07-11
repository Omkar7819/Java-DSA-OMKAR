package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class MergeTwoSortedLLTest {

    @Test
    void mergesTwoSortedLists() {
        Node l1 = LLTestUtil.build(3, 7, 10);
        Node l2 = LLTestUtil.build(2, 5, 8, 12);
        Node merged = MergeTwoSortedLL.solution(l1, l2);
        assertArrayEquals(new int[] {2, 3, 5, 7, 8, 10, 12}, LLTestUtil.toArray(merged));
    }

    @Test
    void mergesWhenFirstListIsEmpty() {
        Node l2 = LLTestUtil.build(1, 2, 3);
        Node merged = MergeTwoSortedLL.solution(null, l2);
        assertArrayEquals(new int[] {1, 2, 3}, LLTestUtil.toArray(merged));
    }

    @Test
    void mergesWhenSecondListIsEmpty() {
        Node l1 = LLTestUtil.build(4, 5, 6);
        Node merged = MergeTwoSortedLL.solution(l1, null);
        assertArrayEquals(new int[] {4, 5, 6}, LLTestUtil.toArray(merged));
    }

    @Test
    void mergesEqualElements() {
        Node l1 = LLTestUtil.build(1, 3, 3);
        Node l2 = LLTestUtil.build(3, 4);
        Node merged = MergeTwoSortedLL.solution(l1, l2);
        assertArrayEquals(new int[] {1, 3, 3, 3, 4}, LLTestUtil.toArray(merged));
    }
}

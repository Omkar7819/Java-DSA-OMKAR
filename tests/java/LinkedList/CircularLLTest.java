package LinkedList;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CircularLLTest {

    private int[] traverse(CircularLL list) {
        List<Integer> values = new ArrayList<>();
        Node curr = list.head;
        if (curr != null) {
            do {
                values.add(curr.data);
                curr = curr.link;
            } while (curr != list.head);
        }
        return values.stream().mapToInt(Integer::intValue).toArray();
    }

    @Test
    void insertAtEndKeepsOrder() {
        CircularLL list = new CircularLL();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        assertArrayEquals(new int[] {1, 2, 3}, traverse(list));
    }

    @Test
    void insertAtFirstAddsToFront() {
        CircularLL list = new CircularLL();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtFirst(10);
        assertArrayEquals(new int[] {10, 1, 2}, traverse(list));
    }

    @Test
    void listRemainsCircular() {
        CircularLL list = new CircularLL();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtFirst(10);

        Node curr = list.head;
        for (int i = 0; i < 3; i++) {
            curr = curr.link;
        }
        assertSame(list.head, curr);
    }

    @Test
    void singleElementPointsToItself() {
        CircularLL list = new CircularLL();
        list.insertAtEnd(5);
        assertSame(list.head, list.head.link);
    }
}

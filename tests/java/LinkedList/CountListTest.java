package LinkedList;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CountListTest {

    @Test
    void countsAllNodes() {
        LinkedList list = new LinkedList();
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        assertEquals(4, CountList.solution(list));
    }

    @Test
    void countsSingleNode() {
        LinkedList list = new LinkedList();
        list.insert(1);
        assertEquals(1, CountList.solution(list));
    }
}

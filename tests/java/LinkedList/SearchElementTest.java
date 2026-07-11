package LinkedList;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SearchElementTest {

    @Test
    void findsExistingElement() {
        Node head = LLTestUtil.build(1, 2, 3, 4, 5);
        assertTrue(SearchElement.solution(head, 3));
    }

    @Test
    void findsHeadElement() {
        Node head = LLTestUtil.build(1, 2, 3);
        assertTrue(SearchElement.solution(head, 1));
    }

    @Test
    void findsTailElement() {
        Node head = LLTestUtil.build(1, 2, 3);
        assertTrue(SearchElement.solution(head, 3));
    }

    @Test
    void returnsFalseForMissingElement() {
        Node head = LLTestUtil.build(1, 2, 3);
        assertFalse(SearchElement.solution(head, 10));
    }

    @Test
    void returnsFalseForEmptyList() {
        assertFalse(SearchElement.solution(null, 1));
    }
}

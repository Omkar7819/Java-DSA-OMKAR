package LinkedList;

/** Test helpers for building and inspecting singly linked lists. */
final class LLTestUtil {

    private LLTestUtil() {
    }

    /** Builds a linked list from the given values and returns the head (null if empty). */
    static Node build(int... values) {
        Node head = null;
        Node tail = null;
        for (int v : values) {
            Node node = new Node(v);
            if (head == null) {
                head = node;
                tail = node;
            } else {
                tail.link = node;
                tail = node;
            }
        }
        return head;
    }

    /** Collects the node data into an array, following links from head. */
    static int[] toArray(Node head) {
        int n = length(head);
        int[] out = new int[n];
        Node curr = head;
        for (int i = 0; i < n; i++) {
            out[i] = curr.data;
            curr = curr.link;
        }
        return out;
    }

    /** Counts nodes reachable from head (assumes no cycle). */
    static int length(Node head) {
        int count = 0;
        for (Node curr = head; curr != null; curr = curr.link) {
            count++;
        }
        return count;
    }
}

package LinkedList;

public class Node {

    int data;
    Node link;

    Node(int data){
        this.data = data;
        this.link = null;
    }

    // Shared traversal print for a singly linked list starting at head.
    public static void print(Node head){
        Node curr = head;
        while(curr != null){
            System.out.print(curr.data + " -> ");
            curr = curr.link;
        }
        System.out.println("null");
    }
}

public class LinkedListInsertionSort {

    // Node class for linked list
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Modified insertion sort for linked list
    public static Node insertionSort(Node head) {

        // Sorted list
        Node sorted = null;

        // Traverse original list
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;

            // Insert current node into sorted list
            sorted = insertInSortedOrder(sorted, current);

            current = nextNode;
        }
        return sorted;
    }

    // Insert node into correct position in sorted list
    private static Node insertInSortedOrder(Node sorted, Node newNode) {

        // Insert at front if sorted list empty or value is smallest
        if (sorted == null || newNode.data <= sorted.data) {
            newNode.next = sorted;
            return newNode;
        }

        // Traverse sorted list
        Node current = sorted;
        while (current.next != null &&
               current.next.data < newNode.data) {
            current = current.next;
        }

        // Insert node
        newNode.next = current.next;
        current.next = newNode;

        return sorted;
    }

    // Print linked list
    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    // Test the insertion sort
    public static void main(String[] args) {

        // Create unsorted list
        Node head = new Node(5);
        head.next = new Node(3);
        head.next.next = new Node(7);
        head.next.next.next = new Node(1);
        head.next.next.next.next = new Node(4);

        System.out.println("Before sorting:");
        printList(head);

        head = insertionSort(head);

        System.out.println("After sorting:");
        printList(head);
    }
}

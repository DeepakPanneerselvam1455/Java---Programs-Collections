// Node class for Circular Doubly Linked List
class Node {
    int data;
    Node prev;
    Node next;

    Node(int data) {
        this.data = data;
        this.prev = this.next = null;
    }
}

// Main class for Circular Doubly Linked List
public class DS_Circular_D_LinkedList {
    private Node head;

    // Constructor
    public DS_Circular_D_LinkedList() {
        head = null;
    }

    // 1. Insert at the end
    public void insertEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            // First node points to itself (circular)
            head = newNode;
            head.next = head;
            head.prev = head;
            return;
        }
        Node last = head.prev;
        last.next = newNode;
        newNode.prev = last;
        newNode.next = head;
        head.prev = newNode;
    }

    // 2. Insert at the beginning
    public void insertBegin(int data) {
        insertEnd(data); // Insert at end
        head = head.prev; // Move head to new node
    }

    // 3. Insert after a given node value
    public boolean insertAfter(int after, int data) {
        if (head == null) return false;
        Node curr = head;
        do {
            if (curr.data == after) {
                Node newNode = new Node(data);
                Node nextNode = curr.next;
                curr.next = newNode;
                newNode.prev = curr;
                newNode.next = nextNode;
                nextNode.prev = newNode;
                if (curr == head.prev) head.prev = newNode; // Update last node if needed
                return true;
            }
            curr = curr.next;
        } while (curr != head);
        return false; // Not found
    }

    // 4. Delete a node by value
    public boolean delete(int data) {
        if (head == null) return false;
        Node curr = head;
        do {
            if (curr.data == data) {
                if (curr.next == curr) { // Only one node
                    head = null;
                } else {
                    curr.prev.next = curr.next;
                    curr.next.prev = curr.prev;
                    if (curr == head) head = curr.next;
                }
                return true;
            }
            curr = curr.next;
        } while (curr != head);
        return false; // Not found
    }

    // 5. Traverse forward
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node curr = head;
        do {
            System.out.print(curr.data + " ");
            curr = curr.next;
        } while (curr != head);
        System.out.println();
    }

    // 6. Traverse backward
    public void displayBackward() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node last = head.prev;
        Node curr = last;
        do {
            System.out.print(curr.data + " ");
            curr = curr.prev;
        } while (curr != last);
        System.out.println();
    }

    // 7. Search for a value
    public boolean search(int data) {
        if (head == null) return false;
        Node curr = head;
        do {
            if (curr.data == data) return true;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    // Main method for demonstration
    public static void main(String[] args) {
        DS_Circular_D_LinkedList list = new DS_Circular_D_LinkedList();

        // Insert elements
        list.insertEnd(10);
        list.insertEnd(20);
        list.insertBegin(5);
        list.insertAfter(10, 15);

        // Display list forward and backward
        System.out.print("Forward: ");
        list.displayForward();
        System.out.print("Backward: ");
        list.displayBackward();

        // Search for elements
        System.out.println("Search 15: " + list.search(15));
        System.out.println("Search 100: " + list.search(100));

        // Delete elements
        list.delete(5);
        list.delete(20);

        // Display after deletion
        System.out.print("After Deletion Forward: ");
        list.displayForward();
    }
}

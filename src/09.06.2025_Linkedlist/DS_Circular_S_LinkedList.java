// Node class represents each element in the circular singly linked list
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Circular Singly Linked List implementation
public class DS_Circular_S_LinkedList {
    private Node head;

    // Insert a node at the end of the list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            head.next = head; // Points to itself, making it circular
        } else {
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head; // Maintain circularity
        }
    }

    // Delete a node with a given value
    public void delete(int key) {
        if (head == null) return;

        Node curr = head, prev = null;

        // If head needs to be deleted
        if (head.data == key) {
            // If only one node
            if (head.next == head) {
                head = null;
                return;
            }
            // Find last node to update its next pointer
            Node last = head;
            while (last.next != head) {
                last = last.next;
            }
            head = head.next;
            last.next = head;
            return;
        }

        // For other nodes
        do {
            prev = curr;
            curr = curr.next;
            if (curr.data == key) {
                prev.next = curr.next;
                return;
            }
        } while (curr != head);
    }

    // Search for a value in the list
    public boolean search(int key) {
        if (head == null) return false;
        Node temp = head;
        do {
            if (temp.data == key) return true;
            temp = temp.next;
        } while (temp != head);
        return false;
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while (temp != head);
        System.out.println();
    }

    // Main method to demonstrate operations
    public static void main(String[] args) {
        DS_Circular_S_LinkedList cll = new DS_Circular_S_LinkedList();
        cll.insert(10);
        cll.insert(20);
        cll.insert(30);
        cll.insert(40);

        System.out.print("Circular Singly Linked List: ");
        cll.display();

        System.out.println("Searching for 20: " + cll.search(20));
        System.out.println("Searching for 50: " + cll.search(50));

        cll.delete(10); // Delete head
        System.out.print("After deleting 10: ");
        cll.display();

        cll.delete(30); // Delete middle node
        System.out.print("After deleting 30: ");
        cll.display();

        cll.delete(40); // Delete last node
        System.out.print("After deleting 40: ");
        cll.display();

        cll.delete(20); // Delete remaining node
        System.out.print("After deleting 20: ");
        cll.display();
    }
}

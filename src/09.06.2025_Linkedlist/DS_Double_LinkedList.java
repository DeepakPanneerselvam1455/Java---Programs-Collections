// Node class represents each element in the doubly linked list
class Node {
    int data;      // Value stored in the node
    Node next;     // Reference to the next node
    Node prev;     // Reference to the previous node

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

// LinkedList class manages the doubly linked list
class LinkedList {
    Node head = null; // Start of the list

    // Add a new element at the end of the list
    void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    // Add a new element at the beginning of the list
    void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Add a new element at a specific position (1-based index)
    void addAtPosition(int data, int pos) {
        if (pos <= 1 || head == null) {
            addFirst(data);
            return;
        }
        Node temp = head;
        int count = 1;
        while (temp.next != null && count < pos - 1) {
            temp = temp.next;
            count++;
        }
        if (temp.next == null) {
            addLast(data);
        } else {
            Node newNode = new Node(data);
            newNode.next = temp.next;
            newNode.prev = temp;
            temp.next.prev = newNode;
            temp.next = newNode;
        }
    }

    // Delete the first node
    void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (head.next == null) {
            head = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    // Delete the last node
    void deleteLast() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.prev.next = null;
    }

    // Delete node at a specific position (1-based index)
    void deleteAtPosition(int pos) {
        if (head == null || pos <= 1) {
            deleteFirst();
            return;
        }
        Node temp = head;
        int count = 1;
        while (temp != null && count < pos) {
            temp = temp.next;
            count++;
        }
        if (temp == null) {
            System.out.println("Position out of range.");
            return;
        }
        if (temp.next == null) {
            deleteLast();
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
    }

    // Search for a value in the list
    boolean search(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Display all elements in the list
    void display() {
        Node temp = head;
        System.out.print("List: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Display all elements in reverse order
    void displayReverse() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        System.out.print("Reverse List: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
}

// Main class to test the LinkedList
public class DS_Double_LinkedList {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Add elements at the end
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        list.display(); // Output: List: 10 20 30

        // Add element at the beginning
        list.addFirst(5);
        list.display(); // Output: List: 5 10 20 30

        // Add element at position 3
        list.addAtPosition(15, 3);
        list.display(); // Output: List: 5 10 15 20 30

        // Delete first element
        list.deleteFirst();
        list.display(); // Output: List: 10 15 20 30

        // Delete last element
        list.deleteLast();
        list.display(); // Output: List: 10 15 20

        // Delete element at position 2
        list.deleteAtPosition(2);
        list.display(); // Output: List: 10 20

        // Search for an element
        System.out.println("Is 20 present? " + list.search(20)); // true
        System.out.println("Is 100 present? " + list.search(100)); // false

        // Display in reverse
        list.displayReverse(); // Output: Reverse List: 20 10
    }
}

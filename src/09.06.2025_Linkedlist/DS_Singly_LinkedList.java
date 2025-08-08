import java.util.Scanner;

// Node class represents each element in the linked list
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// MyLinkedList class manages the linked list operations
class MyLinkedList {
    Node head = null;

    // Add element at the end of the list
    void addElement(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Add element at the beginning of the list
    void addElementAtFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Remove the last element from the list
    void removeElementAtLast() {
        if (head == null) return; // List is empty
        if (head.next == null) { // Only one element
            head = null;
            return;
        }
        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    // Remove the first element from the list
    void removeElementAtFirst() {
        if (head == null) return;
        head = head.next;
    }

    // Remove element at a specific index (0-based)
    void removeElementAtIndex(int index) {
        if (head == null || index < 0) return;
        if (index == 0) {
            head = head.next;
            return;
        }
        Node current = head;
        for (int i = 0; current.next != null && i < index - 1; i++) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // Add element at a specific index (0-based)
    void addElementAtIndex(int index, int data) {
        if (index < 0) return;
        if (index == 0) {
            addElementAtFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node current = head;
        for (int i = 0; current != null && i < index - 1; i++) {
            current = current.next;
        }
        if (current != null) {
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    // Remove the first occurrence of a given element
    void removeFirstGivenElement(int data) {
        if (head == null) return;
        if (head.data == data) {
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data == data) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    // Remove all occurrences of a given element
    void removeAllGivenElement(int data) {
        while (head != null && head.data == data) {
            head = head.next;
        }
        Node current = head;
        while (current != null && current.next != null) {
            if (current.next.data == data) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }

    // Check if the list is empty
    boolean isEmpty() {
        return head == null;
    }

    // Remove all elements from the list
    void empty() {
        head = null;
    }

    // Reverse the linked list
    void reverseList() {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        head = prev;
    }

    // Display all elements in the list
    void displayList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Get the size of the list
    int getSize() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Check if the list contains a given element
    boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    // Sort the list in ascending order
    void sort() {
        if (head == null) return;
        for (Node i = head; i.next != null; i = i.next) {
            for (Node j = i.next; j != null; j = j.next) {
                if (i.data > j.data) {
                    int temp = i.data;
                    i.data = j.data;
                    j.data = temp;
                }
            }
        }
    }

    // Print the maximum value in the list
    void max() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        int max = head.data;
        Node current = head.next;
        while (current != null) {
            if (current.data > max) max = current.data;
            current = current.next;
        }
        System.out.println("Max = " + max);
    }

    // Print the minimum value in the list
    void min() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        int min = head.data;
        Node current = head.next;
        while (current != null) {
            if (current.data < min) min = current.data;
            current = current.next;
        }
        System.out.println("Min = " + min);
    }

    // Add two singly linked lists (element-wise sum)
    static MyLinkedList addLists(MyLinkedList l1, MyLinkedList l2) {
        MyLinkedList result = new MyLinkedList();
        Node n1 = l1.head, n2 = l2.head;
        while (n1 != null || n2 != null) {
            int v1 = (n1 != null) ? n1.data : 0;
            int v2 = (n2 != null) ? n2.data : 0;
            result.addElement(v1 + v2);
            if (n1 != null) n1 = n1.next;
            if (n2 != null) n2 = n2.next;
        }
        return result;
    }

    // Subtract two singly linked lists (element-wise difference: l1 - l2)
    static MyLinkedList subLists(MyLinkedList l1, MyLinkedList l2) {
        MyLinkedList result = new MyLinkedList();
        Node n1 = l1.head, n2 = l2.head;
        while (n1 != null || n2 != null) {
            int v1 = (n1 != null) ? n1.data : 0;
            int v2 = (n2 != null) ? n2.data : 0;
            result.addElement(v1 - v2);
            if (n1 != null) n1 = n1.next;
            if (n2 != null) n2 = n2.next;
        }
        return result;
    }

    // Multiply two singly linked lists (element-wise product)
    static MyLinkedList mulLists(MyLinkedList l1, MyLinkedList l2) {
        MyLinkedList result = new MyLinkedList();
        Node n1 = l1.head, n2 = l2.head;
        while (n1 != null || n2 != null) {
            int v1 = (n1 != null) ? n1.data : 1;
            int v2 = (n2 != null) ? n2.data : 1;
            result.addElement(v1 * v2);
            if (n1 != null) n1 = n1.next;
            if (n2 != null) n2 = n2.next;
        }
        return result;
    }
}

// Main class to test the MyLinkedList
public class DS_Singly_LinkedList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // INSTRUCTIONS: This program demonstrates various singly linked list operations.
        // You will be prompted to enter the first element for two lists.
        // The program will then perform add, remove, search, reverse, sort, and arithmetic operations.

        // --- List 1 Operations ---
        System.out.print("Enter the first element for List 1: ");
        int n1 = sc.nextInt();
        MyLinkedList ll1 = new MyLinkedList();
        ll1.addElement(n1);
        // Add more elements to List 1
        ll1.addElement(6);
        ll1.addElement(9);
        ll1.addElement(10);
        ll1.addElement(11);
        ll1.addElement(12);
        ll1.addElement(5);
        ll1.addElement(13);
        ll1.addElement(5);
        ll1.addElement(14);
        ll1.addElement(5);
        ll1.addElement(15);

        System.out.println("\nInitial List 1:");
        ll1.displayList();

        // Add element at the beginning
        System.out.println("Adding 0 at the beginning of List 1...");
        ll1.addElementAtFirst(0);
        ll1.displayList();

        // Remove last element
        System.out.println("Removing last element from List 1...");
        ll1.removeElementAtLast();
        ll1.displayList();

        // Remove first element
        System.out.println("Removing first element from List 1...");
        ll1.removeElementAtFirst();
        ll1.displayList();

        // Remove element at index 2
        System.out.println("Removing element at index 2 from List 1...");
        ll1.removeElementAtIndex(2);
        ll1.displayList();

        // Remove first occurrence of 5
        System.out.println("Removing first occurrence of 5 from List 1...");
        ll1.removeFirstGivenElement(5);
        ll1.displayList();

        // Remove all occurrences of 5
        System.out.println("Removing all occurrences of 5 from List 1...");
        ll1.removeAllGivenElement(5);
        ll1.displayList();

        // Add 25 at index 5
        System.out.println("Adding 25 at index 5 in List 1...");
        ll1.addElementAtIndex(5, 25);
        ll1.displayList();

        // Check if list is empty, get size, check for element
        System.out.println("Is List 1 empty? " + ll1.isEmpty());
        System.out.println("Size of List 1: " + ll1.getSize());
        System.out.println("Does List 1 contain 25? " + ll1.contains(25));

        // Reverse the list
        System.out.println("Reversing Listçal1...");
        ll1.reverseList();
        ll1.displayList();

        // Sort the list
        System.out.println("Sorting List 1...");
        ll1.sort();
        ll1.displayList();

        // Print max and min
        ll1.max();
        ll1.min();

        // --- List 2 Operations ---
        System.out.print("\nEnter the first element for List 2: ");
        int n2 = sc.nextInt();
        MyLinkedList ll2 = new MyLinkedList();
        ll2.addElement(n2);
        // Add more elements to List 2
        ll2.addElement(3);
        ll2.addElement(7);
        ll2.addElement(8);
        ll2.addElement(2);
        ll2.addElement(4);
        ll2.addElement(1);
        ll2.addElement(5);
        ll2.addElement(9);

        System.out.println("\nInitial List 2:");
        ll2.displayList();

        // Add element at the beginning
        System.out.println("Adding 100 at the beginning of List 2...");
        ll2.addElementAtFirst(100);
        ll2.displayList();

        // Remove last element
        System.out.println("Removing last element from List 2...");
        ll2.removeElementAtLast();
        ll2.displayList();

        // Remove first element
        System.out.println("Removing first element from List 2...");
        ll2.removeElementAtFirst();
        ll2.displayList();

        // Remove element at index 2
        System.out.println("Removing element at index 2 from List 2...");
        ll2.removeElementAtIndex(2);
        ll2.displayList();

        // Remove first occurrence of 5
        System.out.println("Removing first occurrence of 5 from List 2...");
        ll2.removeFirstGivenElement(5);
        ll2.displayList();

        // Remove all occurrences of 5
        System.out.println("Removing all occurrences of 5 from List 2...");
        ll2.removeAllGivenElement(5);
        ll2.displayList();

        // Add 50 at index 3
        System.out.println("Adding 50 at index 3 in List 2...");
        ll2.addElementAtIndex(3, 50);
        ll2.displayList();

        // Check if list is empty, get size, check for element
        System.out.println("Is List 2 empty? " + ll2.isEmpty());
        System.out.println("Size of List 2: " + ll2.getSize());
        System.out.println("Does List 2 contain 50? " + ll2.contains(50));

        // Reverse the list
        System.out.println("Reversing List 2...");
        ll2.reverseList();
        ll2.displayList();

        // Sort the list
        System.out.println("Sorting List 2...");
        ll2.sort();
        ll2.displayList();

        // Print max and min
        ll2.max();
        ll2.min();

        // --- Arithmetic Operations on Lists ---
        System.out.println("\nSum of List 1 and List 2 (element-wise):");
        MyLinkedList sumList = MyLinkedList.addLists(ll1, ll2);
        sumList.displayList();

        System.out.println("Difference of List 1 and List 2 (element-wise):");
        MyLinkedList diffList = MyLinkedList.subLists(ll1, ll2);
        diffList.displayList();

        System.out.println("Product of List 1 and List 2 (element-wise):");
        MyLinkedList prodList = MyLinkedList.mulLists(ll1, ll2);
        prodList.displayList();

        // Empty both lists
        System.out.println("\nEmptying both lists...");
        ll1.empty();
        ll2.empty();
        System.out.println("Is List 1 empty? " + ll1.isEmpty());
        System.out.println("Is List 2 empty? " + ll2.isEmpty());

        sc.close();
    }
}
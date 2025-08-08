/*5.Given a linked list, determine if it has a cycle in it using constant space.

Test Case:
Input: 3 → 2 → 0 → -4 → points back to node with value 2
Output: true */

import java.util.HashSet;
import java.util.Set;
public class LinkedListCycle {
    public static boolean hasCycle(ListNode head) {
        Set<ListNode> visitedNodes = new HashSet<>();
        ListNode current = head;

        while (current != null) {
            if (visitedNodes.contains(current)) {
                return true; // Cycle detected
            }
            visitedNodes.add(current);
            current = current.next;
        }

        return false; // No cycle detected
    }

    public static void main(String[] args) {
        // Example usage
        ListNode head = new ListNode(3);
        head.next = new ListNode(2);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(-4);
        head.next.next.next.next = head.next; // Creates a cycle

        boolean result = hasCycle(head);
        System.out.println("Has cycle: " + result); // Output: true
    }
}
class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; }
}

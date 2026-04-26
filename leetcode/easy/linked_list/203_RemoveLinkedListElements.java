/**
 * LeetCode Problem: Remove Linked List Elements
 * Problem Number: 203
 * Difficulty: Easy
 */

public class RemoveLinkedListElements {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Single Pass with Dummy Node
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode curr = dummy;
        
        while (curr.next != null) {
            if (curr.next.val == val) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        
        return dummy.next;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(6);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next.next = new ListNode(6);
        
        RemoveLinkedListElements solution = new RemoveLinkedListElements();
        ListNode result = solution.removeElements(head, 6);
        
        System.out.println("After removing 6:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

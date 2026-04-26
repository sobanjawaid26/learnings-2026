/**
 * LeetCode Problem: Middle of the Linked List
 * Problem Number: 876
 * Difficulty: Easy
 */

public class MiddleOfLinkedList {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Slow and Fast Pointer
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return slow;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        MiddleOfLinkedList solution = new MiddleOfLinkedList();
        ListNode result = solution.middleNode(head);
        
        System.out.println("Middle node:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

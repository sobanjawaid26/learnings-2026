/**
 * LeetCode Problem: Remove Nth Node From End of List
 * Problem Number: 19
 * Difficulty: Easy
 */

public class RemoveNthNodeFromEnd {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Two Pass with Dummy
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        ListNode first = dummy;
        ListNode second = dummy;
        
        for (int i = 0; i <= n; i++) {
            first = first.next;
        }
        
        while (first != null) {
            first = first.next;
            second = second.next;
        }
        
        second.next = second.next.next;
        
        return dummy.next;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        RemoveNthNodeFromEnd solution = new RemoveNthNodeFromEnd();
        ListNode result = solution.removeNthFromEnd(head, 2);
        
        System.out.println("After removing 2nd from end:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

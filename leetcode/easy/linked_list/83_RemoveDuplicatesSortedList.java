/**
 * LeetCode Problem: Remove Duplicates from Sorted List
 * Problem Number: 83
 * Difficulty: Easy
 */

public class RemoveDuplicatesSortedList {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Single Pass with Duplicate Check
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;
        
        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        
        return head;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(1);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(3);
        head.next.next.next.next = new ListNode(3);
        
        RemoveDuplicatesSortedList solution = new RemoveDuplicatesSortedList();
        ListNode result = solution.deleteDuplicates(head);
        
        System.out.println("After removing duplicates:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

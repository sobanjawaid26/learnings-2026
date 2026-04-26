/**
 * LeetCode Problem: Reverse Linked List II
 * Problem Number: 92
 * Difficulty: Easy/Medium variant
 */

public class ReverseLinkedListII {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Iterative Reversal of Sublist
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        
        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }
        
        ListNode curr = prev.next;
        
        for (int i = 0; i < right - left; i++) {
            ListNode nextNode = curr.next;
            curr.next = nextNode.next;
            nextNode.next = prev.next;
            prev.next = nextNode;
        }
        
        return dummy.next;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        ReverseLinkedListII solution = new ReverseLinkedListII();
        ListNode result = solution.reverseBetween(head, 2, 4);
        
        System.out.println("Reversed between 2 and 4:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

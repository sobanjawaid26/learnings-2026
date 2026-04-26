/**
 * LeetCode Problem: Swap Nodes in Pairs
 * Problem Number: 24
 * Difficulty: Easy
 */

public class SwapNodesInPairs {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Iterative Swap with Dummy
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;
            
            prev.next = second;
            first.next = second.next;
            second.next = first;
            
            prev = first;
        }
        
        return dummy.next;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        
        SwapNodesInPairs solution = new SwapNodesInPairs();
        ListNode result = solution.swapPairs(head);
        
        System.out.println("After swapping pairs:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

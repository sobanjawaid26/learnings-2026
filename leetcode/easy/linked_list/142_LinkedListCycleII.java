/**
 * LeetCode Problem: Linked List Cycle II
 * Problem Number: 142
 * Difficulty: Easy
 */

public class LinkedListCycleII {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Floyd's Algorithm with Phase 2
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        
        ListNode slow = head;
        ListNode fast = head;
        
        // Phase 1: Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            
            if (slow == fast) {
                // Phase 2: Find cycle start
                ListNode ptr1 = head;
                ListNode ptr2 = slow;
                
                while (ptr1 != ptr2) {
                    ptr1 = ptr1.next;
                    ptr2 = ptr2.next;
                }
                
                return ptr1;
            }
        }
        
        return null;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node0 = new ListNode(0);
        ListNode nodeNeg4 = new ListNode(-4);
        
        head.next = node2;
        node2.next = node0;
        node0.next = nodeNeg4;
        nodeNeg4.next = node2;
        
        LinkedListCycleII solution = new LinkedListCycleII();
        ListNode result = solution.detectCycle(head);
        
        System.out.println("Cycle starts at: " + (result != null ? result.val : "null"));
    }
}

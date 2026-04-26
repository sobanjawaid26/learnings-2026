/**
 * LeetCode Problem: Rotate List
 * Problem Number: 61
 * Difficulty: Easy
 */

public class RotateList {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Circle Connect and Cut
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        
        int length = 0;
        ListNode curr = head;
        ListNode tail = null;
        
        // Find length and tail
        while (curr != null) {
            length++;
            tail = curr;
            curr = curr.next;
        }
        
        k = k % length;
        
        if (k == 0) {
            return head;
        }
        
        // Connect tail to head (circle)
        tail.next = head;
        
        // Find new tail (length - k steps from head)
        curr = head;
        for (int i = 0; i < length - k - 1; i++) {
            curr = curr.next;
        }
        
        ListNode newHead = curr.next;
        curr.next = null;
        
        return newHead;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        RotateList solution = new RotateList();
        ListNode result = solution.rotateRight(head, 2);
        
        System.out.println("After rotating by 2:");
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }
}

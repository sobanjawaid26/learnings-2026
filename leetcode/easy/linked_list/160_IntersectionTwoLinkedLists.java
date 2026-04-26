/**
 * LeetCode Problem: Intersection of Two Linked Lists
 * Problem Number: 160
 * Difficulty: Easy
 */

public class IntersectionTwoLinkedLists {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Two Pointer Approach
     * Time Complexity: O(m + n)
     * Space Complexity: O(1)
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        
        ListNode a = headA;
        ListNode b = headB;
        
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        
        return a;
    }
    
    public static void main(String[] args) {
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);
        
        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;
        
        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;
        
        IntersectionTwoLinkedLists solution = new IntersectionTwoLinkedLists();
        ListNode result = solution.getIntersectionNode(headA, headB);
        
        System.out.println("Intersection value: " + (result != null ? result.val : "null"));
    }
}

/**
 * LeetCode Problem: Delete Node in a Linked List
 * Problem Number: 237
 * Difficulty: Easy
 */

public class DeleteNodeLinkedList {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }
    
    /**
     * Copy Value Approach (unusual method)
     * Time Complexity: O(1)
     * Space Complexity: O(1)
     */
    public void deleteNode(ListNode node) {
        // Copy next node's value to current
        node.val = node.next.val;
        // Skip next node
        node.next = node.next.next;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(4);
        ListNode node2 = new ListNode(5);
        ListNode node3 = new ListNode(1);
        ListNode node4 = new ListNode(9);
        
        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        
        DeleteNodeLinkedList solution = new DeleteNodeLinkedList();
        solution.deleteNode(node2); // Delete node with value 5
        
        System.out.println("After deletion:");
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
    }
}

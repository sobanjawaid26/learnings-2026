/**
 * LeetCode Problem: Kth Largest Element in an Array
 * Problem Number: 215
 * Difficulty: Medium
 */

public class KthLargestElement {
    
    /**
     * Min Heap Approach
     * Time Complexity: O(n log k)
     * Space Complexity: O(k)
     */
    public int findKthLargest(int[] nums, int k) {
        java.util.PriorityQueue<Integer> minHeap = 
            new java.util.PriorityQueue<>();
        
        for (int num : nums) {
            minHeap.offer(num);
            
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        return minHeap.peek();
    }
    
    public static void main(String[] args) {
        KthLargestElement solution = new KthLargestElement();
        
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        int result = solution.findKthLargest(nums, k);
        
        System.out.println("Kth largest: " + result);
    }
}

/**
 * LeetCode Problem: Remove Duplicates from Sorted Array II
 * Problem Number: 80
 * Difficulty: Hard
 */

public class RemoveDuplicatesSortedArrayII {
    
    /**
     * Two Pointer Approach with Count
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int removeDuplicates(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int k = 2; // At most 2 duplicates allowed
        
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
    
    public static void main(String[] args) {
        RemoveDuplicatesSortedArrayII solution = new RemoveDuplicatesSortedArrayII();
        
        int[] nums = {1, 1, 1, 2, 2, 3};
        int length = solution.removeDuplicates(nums);
        
        System.out.println("New length: " + length);
        System.out.println("Array: ");
        for (int i = 0; i < length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

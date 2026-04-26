/**
 * LeetCode Problem: Remove Duplicates from Sorted Array
 * Problem Number: 26
 * Difficulty: Easy
 */

public class RemoveDuplicates {
    
    /**
     * Two Pointer Approach
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Modifies the array in-place and returns the number of unique elements
     */
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        
        int k = 1; // k tracks the position for the next unique element
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
    
    public static void main(String[] args) {
        RemoveDuplicates solution = new RemoveDuplicates();
        
        int[] nums = {1, 1, 2};
        int result = solution.removeDuplicates(nums);
        
        System.out.println("Number of unique elements: " + result);
        System.out.print("Modified array: ");
        for (int i = 0; i < result; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

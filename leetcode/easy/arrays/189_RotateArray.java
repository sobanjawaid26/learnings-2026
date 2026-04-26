/**
 * LeetCode Problem: Rotate Array
 * Problem Number: 189
 * Difficulty: Easy
 */

public class RotateArray {
    
    /**
     * Reverse Method (Optimal)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * Rotates array by reversing subarrays
     */
    public void rotate(int[] nums, int k) {
        if (nums == null || nums.length == 0) return;
        
        k = k % nums.length; // Handle k > array length
        
        // Reverse entire array
        reverse(nums, 0, nums.length - 1);
        
        // Reverse first k elements
        reverse(nums, 0, k - 1);
        
        // Reverse remaining elements
        reverse(nums, k, nums.length - 1);
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    
    public static void main(String[] args) {
        RotateArray solution = new RotateArray();
        
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        solution.rotate(nums, 3);
        
        System.out.print("Rotated array: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

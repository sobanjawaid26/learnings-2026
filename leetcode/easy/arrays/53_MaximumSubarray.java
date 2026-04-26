/**
 * LeetCode Problem: Maximum Subarray
 * Problem Number: 53
 * Difficulty: Easy
 */

public class MaximumSubarray {
    
    /**
     * Kadane's Algorithm
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
    
    public static void main(String[] args) {
        MaximumSubarray solution = new MaximumSubarray();
        
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int result = solution.maxSubArray(nums);
        
        System.out.println("Maximum subarray sum: " + result);
    }
}

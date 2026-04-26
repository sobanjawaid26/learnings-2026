/**
 * LeetCode Problem: First Missing Positive
 * Problem Number: 41
 * Difficulty: Hard
 */

public class FirstMissingPositive {
    
    /**
     * In-place Array Marking
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int firstMissingPositive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 1;
        }
        
        int n = nums.length;
        
        // Step 1: Mark numbers out of range and negatives
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        
        // Step 2: Use index to mark presence (negative sign)
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);
            }
        }
        
        // Step 3: Find first positive (missing number)
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        
        return n + 1;
    }
    
    public static void main(String[] args) {
        FirstMissingPositive solution = new FirstMissingPositive();
        
        int[] nums = {1, 2, 0};
        int result = solution.firstMissingPositive(nums);
        
        System.out.println("First missing positive: " + result);
    }
}

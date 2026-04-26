/**
 * LeetCode Problem: 3Sum
 * Problem Number: 15
 * Difficulty: Medium
 */

public class ThreeSum {
    
    /**
     * Two Pointer Approach after sorting
     * Time Complexity: O(n^2)
     * Space Complexity: O(1) excluding output
     */
    public java.util.List<java.util.List<Integer>> threeSum(int[] nums) {
        java.util.List<java.util.List<Integer>> result = new java.util.ArrayList<>();
        
        if (nums == null || nums.length < 3) {
            return result;
        }
        
        // Sort array
        java.util.Arrays.sort(nums);
        
        for (int i = 0; i < nums.length - 2; i++) {
            // Optimization: if current number is positive, no triplet sums to 0
            if (nums[i] > 0) break;
            
            // Skip duplicates
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            
            int left = i + 1;
            int right = nums.length - 1;
            int target = -nums[i];
            
            while (left < right) {
                int sum = nums[left] + nums[right];
                
                if (sum == target) {
                    result.add(java.util.Arrays.asList(nums[i], nums[left], nums[right]));
                    
                    // Skip duplicates for left
                    while (left < right && nums[left] == nums[left + 1]) {
                        left++;
                    }
                    // Skip duplicates for right
                    while (left < right && nums[right] == nums[right - 1]) {
                        right--;
                    }
                    
                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        ThreeSum solution = new ThreeSum();
        
        int[] nums = {-1, 0, 1, 2, -1, -4};
        java.util.List<java.util.List<Integer>> result = solution.threeSum(nums);
        
        System.out.println("3Sum result: " + result);
    }
}

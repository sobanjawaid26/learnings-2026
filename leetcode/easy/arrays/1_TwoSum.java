/**
 * LeetCode Problem: Two Sum
 * Problem Number: 1
 * Difficulty: Easy
 */

public class TwoSum {
    
    /**
     * Approach 1: Hash Map (Optimal)
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int[] twoSumHashMap(int[] nums, int target) {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            
            map.put(nums[i], i);
        }
        
        return new int[]{};
    }
    
    /**
     * Approach 2: Brute Force
     * Time Complexity: O(n^2)
     * Space Complexity: O(1)
     */
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }
    
    public static void main(String[] args) {
        TwoSum solution = new TwoSum();
        
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        
        int[] result = solution.twoSumHashMap(nums, target);
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
    }
}

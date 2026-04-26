/**
 * LeetCode Problem: Subarray Sum Equals K
 * Problem Number: 560
 * Difficulty: Medium
 */

public class SubarraySumEqualsK {
    
    /**
     * Hash Map with Prefix Sum
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int subarraySum(int[] nums, int k) {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        map.put(0, 1);
        
        int count = 0;
        int prefixSum = 0;
        
        for (int num : nums) {
            prefixSum += num;
            
            // Check if (prefixSum - k) exists
            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }
            
            // Add current prefixSum to map
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        SubarraySumEqualsK solution = new SubarraySumEqualsK();
        
        int[] nums = {1, 1, 1};
        int k = 2;
        int result = solution.subarraySum(nums, k);
        
        System.out.println("Subarrays with sum k: " + result);
    }
}

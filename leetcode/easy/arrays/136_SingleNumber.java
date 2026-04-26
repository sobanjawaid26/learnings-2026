/**
 * LeetCode Problem: Single Number
 * Problem Number: 136
 * Difficulty: Easy
 */

public class SingleNumber {
    
    /**
     * XOR Approach (Optimal)
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     * 
     * XOR has properties:
     * - a ^ a = 0
     * - a ^ 0 = a
     * - XOR is commutative and associative
     */
    public int singleNumber(int[] nums) {
        int result = 0;
        
        for (int num : nums) {
            result ^= num;
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        SingleNumber solution = new SingleNumber();
        
        int[] nums = {2, 2, 1};
        int result = solution.singleNumber(nums);
        
        System.out.println("Single number: " + result);
    }
}

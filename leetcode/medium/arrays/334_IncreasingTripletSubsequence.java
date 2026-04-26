/**
 * LeetCode Problem: Increasing Triplet Subsequence
 * Problem Number: 334
 * Difficulty: Medium
 */

public class IncreasingTripletSubsequence {
    
    /**
     * Single Pass with Two Variables
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public boolean increasingTriplet(int[] nums) {
        if (nums.length < 3) {
            return false;
        }
        
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        
        for (int num : nums) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
            } else {
                return true;
            }
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        IncreasingTripletSubsequence solution = new IncreasingTripletSubsequence();
        
        int[] nums = {1, 2, 0, 3};
        boolean result = solution.increasingTriplet(nums);
        
        System.out.println("Has increasing triplet: " + result);
    }
}

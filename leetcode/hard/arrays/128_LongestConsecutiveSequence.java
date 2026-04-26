/**
 * LeetCode Problem: Longest Consecutive Sequence
 * Problem Number: 128
 * Difficulty: Hard
 */

import java.util.*;

public class LongestConsecutiveSequence {
    
    /**
     * Set-based Approach
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        Set<Integer> numSet = new HashSet<>(Arrays.asList(
            Arrays.stream(nums).boxed().toArray(Integer[]::new)
        ));
        
        int maxLength = 0;
        
        for (int num : numSet) {
            // Only start counting from sequence start
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentLength = 1;
                
                while (numSet.contains(currentNum + 1)) {
                    currentNum++;
                    currentLength++;
                }
                
                maxLength = Math.max(maxLength, currentLength);
            }
        }
        
        return maxLength;
    }
    
    public static void main(String[] args) {
        LongestConsecutiveSequence solution = new LongestConsecutiveSequence();
        
        int[] nums = {100, 4, 200, 1, 3, 2};
        int result = solution.longestConsecutive(nums);
        
        System.out.println("Longest consecutive sequence: " + result);
    }
}

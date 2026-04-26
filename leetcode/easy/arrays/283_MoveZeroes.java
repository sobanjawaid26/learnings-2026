/**
 * LeetCode Problem: Move Zeroes
 * Problem Number: 283
 * Difficulty: Easy
 */

public class MoveZeroes {
    
    /**
     * Two Pointer Approach
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public void moveZeroes(int[] nums) {
        int nonZeroIndex = 0;
        
        // Move all non-zero elements to the front
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[nonZeroIndex] = nums[i];
                nonZeroIndex++;
            }
        }
        
        // Fill remaining positions with zeros
        while (nonZeroIndex < nums.length) {
            nums[nonZeroIndex] = 0;
            nonZeroIndex++;
        }
    }
    
    public static void main(String[] args) {
        MoveZeroes solution = new MoveZeroes();
        
        int[] nums = {0, 1, 0, 3, 12};
        solution.moveZeroes(nums);
        
        System.out.print("After moving zeroes: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

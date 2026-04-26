/**
 * LeetCode Problem: Two Sum II - Input Array Is Sorted
 * Problem Number: 167
 * Difficulty: Medium
 */

public class TwoSumII {
    
    /**
     * Two Pointer Approach
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        
        return new int[]{-1, -1};
    }
    
    public static void main(String[] args) {
        TwoSumII solution = new TwoSumII();
        
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        int[] result = solution.twoSum(numbers, target);
        
        System.out.println("Indices: [" + result[0] + ", " + result[1] + "]");
    }
}

/**
 * LeetCode Problem: Next Permutation
 * Problem Number: 31
 * Difficulty: Medium
 */

public class NextPermutation {
    
    /**
     * In-Place Permutation
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public void nextPermutation(int[] nums) {
        int i = nums.length - 2;
        
        // Find rightmost position where nums[i] < nums[i+1]
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }
        
        if (i >= 0) {
            // Find rightmost element greater than nums[i]
            int j = nums.length - 1;
            while (j > i && nums[j] <= nums[i]) {
                j--;
            }
            // Swap
            swap(nums, i, j);
        }
        
        // Reverse from i+1 to end
        reverse(nums, i + 1, nums.length - 1);
    }
    
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
    
    public static void main(String[] args) {
        NextPermutation solution = new NextPermutation();
        
        int[] nums = {1, 2, 3};
        solution.nextPermutation(nums);
        
        System.out.print("Next permutation: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}

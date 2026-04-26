/**
 * LeetCode Problem: Remove Element
 * Problem Number: 27
 * Difficulty: Easy
 */

public class RemoveElement {
    
    /**
     * Two Pointer Approach
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int removeElement(int[] nums, int val) {
        int k = 0;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
    
    public static void main(String[] args) {
        RemoveElement solution = new RemoveElement();
        
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int result = solution.removeElement(nums, val);
        
        System.out.println("Number of elements: " + result);
        System.out.print("Modified array: ");
        for (int i = 0; i < result; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}

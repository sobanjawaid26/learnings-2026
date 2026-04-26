/**
 * LeetCode Problem: Product of Array Except Self
 * Problem Number: 238
 * Difficulty: Medium
 */

public class ProductOfArrayExceptSelf {
    
    /**
     * Prefix and Suffix Product Approach
     * Time Complexity: O(n)
     * Space Complexity: O(1) excluding output array
     */
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        
        // Fill result with 1s
        java.util.Arrays.fill(result, 1);
        
        // Calculate prefix products
        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }
        
        // Calculate suffix products and multiply
        int suffix = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        ProductOfArrayExceptSelf solution = new ProductOfArrayExceptSelf();
        
        int[] nums = {1, 2, 3, 4};
        int[] result = solution.productExceptSelf(nums);
        
        System.out.print("Product except self: ");
        for (int val : result) {
            System.out.print(val + " ");
        }
    }
}

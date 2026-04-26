/**
 * LeetCode Problem: Contains Duplicate
 * Problem Number: 217
 * Difficulty: Easy
 */

public class ContainsDuplicate {
    
    /**
     * Hash Set Approach
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public boolean containsDuplicate(int[] nums) {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        
        for (int num : nums) {
            if (seen.contains(num)) {
                return true;
            }
            seen.add(num);
        }
        
        return false;
    }
    
    public static void main(String[] args) {
        ContainsDuplicate solution = new ContainsDuplicate();
        
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("Contains duplicate: " + solution.containsDuplicate(nums1));
        
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("Contains duplicate: " + solution.containsDuplicate(nums2));
    }
}

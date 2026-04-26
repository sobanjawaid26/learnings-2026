/**
 * LeetCode Problem: Majority Element II
 * Problem Number: 229
 * Difficulty: Medium
 */

public class MajorityElementII {
    
    /**
     * Boyer-Moore Voting Algorithm for multiple candidates
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public java.util.List<Integer> majorityElement(int[] nums) {
        java.util.List<Integer> result = new java.util.ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }
        
        int candidate1 = 0, candidate2 = 0;
        int count1 = 0, count2 = 0;
        
        // First pass: find candidates
        for (int num : nums) {
            if (num == candidate1) {
                count1++;
            } else if (num == candidate2) {
                count2++;
            } else if (count1 == 0) {
                candidate1 = num;
                count1 = 1;
            } else if (count2 == 0) {
                candidate2 = num;
                count2 = 1;
            } else {
                count1--;
                count2--;
            }
        }
        
        // Second pass: verify candidates
        count1 = 0;
        count2 = 0;
        for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }
        
        if (count1 > nums.length / 3) {
            result.add(candidate1);
        }
        if (count2 > nums.length / 3) {
            result.add(candidate2);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        MajorityElementII solution = new MajorityElementII();
        
        int[] nums = {3, 2, 3};
        java.util.List<Integer> result = solution.majorityElement(nums);
        
        System.out.println("Majority elements: " + result);
    }
}

/**
 * LeetCode Problem: Majority Element
 * Problem Number: 169
 * Difficulty: Easy
 */

public class MajorityElement {
    
    /**
     * Boyer-Moore Voting Algorithm
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     */
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;
        
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        
        return candidate;
    }
    
    public static void main(String[] args) {
        MajorityElement solution = new MajorityElement();
        
        int[] nums = {3, 2, 3};
        int result = solution.majorityElement(nums);
        
        System.out.println("Majority element: " + result);
    }
}

/**
 * LeetCode Problem: Plus One
 * Problem Number: 66
 * Difficulty: Easy
 */

public class PlusOne {
    
    /**
     * Approach: Handle carry propagation
     * Time Complexity: O(n)
     * Space Complexity: O(1) in average case, O(n) if all 9s
     */
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        
        // All digits were 9, need new array
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
    
    public static void main(String[] args) {
        PlusOne solution = new PlusOne();
        
        int[] digits = {1, 2, 3};
        int[] result = solution.plusOne(digits);
        
        System.out.print("Plus one: ");
        for (int digit : result) {
            System.out.print(digit + " ");
        }
    }
}

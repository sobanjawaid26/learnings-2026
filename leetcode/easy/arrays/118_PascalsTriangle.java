/**
 * LeetCode Problem: Pascal's Triangle
 * Problem Number: 118
 * Difficulty: Easy
 */

public class PascalsTriangle {
    
    /**
     * Generate Pascal's Triangle
     * Time Complexity: O(n^2)
     * Space Complexity: O(n^2) for result
     */
    public java.util.List<java.util.List<Integer>> generate(int numRows) {
        java.util.List<java.util.List<Integer>> result = 
            new java.util.ArrayList<>();
        
        for (int i = 0; i < numRows; i++) {
            java.util.List<Integer> row = new java.util.ArrayList<>();
            
            for (int j = 0; j <= i; j++) {
                // First and last elements are always 1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // Sum of two elements from previous row
                    int left = result.get(i - 1).get(j - 1);
                    int right = result.get(i - 1).get(j);
                    row.add(left + right);
                }
            }
            
            result.add(row);
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        PascalsTriangle solution = new PascalsTriangle();
        
        java.util.List<java.util.List<Integer>> result = solution.generate(5);
        
        for (java.util.List<Integer> row : result) {
            System.out.println(row);
        }
    }
}

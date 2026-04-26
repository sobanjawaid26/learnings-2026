/**
 * LeetCode Problem: Maximal Rectangle
 * Problem Number: 85
 * Difficulty: Hard
 */

public class MaximalRectangle {
    
    /**
     * Dynamic Programming with Histogram Height
     * Time Complexity: O(m * n)
     * Space Complexity: O(n)
     */
    public int maximalRectangle(char[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return 0;
        }
        
        int m = matrix.length;
        int n = matrix[0].length;
        int[] heights = new int[n];
        int maxArea = 0;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == '1') {
                    heights[j]++;
                } else {
                    heights[j] = 0;
                }
            }
            
            // Apply largest rectangle in histogram
            maxArea = Math.max(maxArea, largestRectangle(heights));
        }
        
        return maxArea;
    }
    
    private int largestRectangle(int[] heights) {
        java.util.Stack<Integer> stack = new java.util.Stack<>();
        int maxArea = 0;
        int index = 0;
        
        while (index < heights.length) {
            if (stack.isEmpty() || heights[index] >= heights[stack.peek()]) {
                stack.push(index);
                index++;
            } else {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? index : index - stack.peek() - 1;
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
        }
        
        while (!stack.isEmpty()) {
            int height = heights[stack.pop()];
            int width = stack.isEmpty() ? index : index - stack.peek() - 1;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }
        
        return maxArea;
    }
    
    public static void main(String[] args) {
        MaximalRectangle solution = new MaximalRectangle();
        
        char[][] matrix = {
            {'1', '0', '1', '0', '0'},
            {'1', '0', '1', '1', '1'},
            {'1', '1', '1', '1', '1'},
            {'1', '0', '0', '1', '0'}
        };
        
        int result = solution.maximalRectangle(matrix);
        System.out.println("Maximal rectangle area: " + result);
    }
}

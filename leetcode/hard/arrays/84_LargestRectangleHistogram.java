/**
 * LeetCode Problem: Largest Rectangle in Histogram
 * Problem Number: 84
 * Difficulty: Hard
 */

import java.util.*;

public class LargestRectangleHistogram {
    
    /**
     * Stack-based Approach
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int index = 0;
        
        while (index < heights.length) {
            // If current bar is higher than stack top, push
            if (stack.isEmpty() || heights[index] >= heights[stack.peek()]) {
                stack.push(index);
                index++;
            } else {
                // Pop and calculate area
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? index : index - stack.peek() - 1;
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }
        }
        
        // Pop remaining bars and calculate area
        while (!stack.isEmpty()) {
            int height = heights[stack.pop()];
            int width = stack.isEmpty() ? index : index - stack.peek() - 1;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }
        
        return maxArea;
    }
    
    public static void main(String[] args) {
        LargestRectangleHistogram solution = new LargestRectangleHistogram();
        
        int[] heights = {2, 1, 5, 6, 2, 3};
        int result = solution.largestRectangleArea(heights);
        
        System.out.println("Largest rectangle area: " + result);
    }
}

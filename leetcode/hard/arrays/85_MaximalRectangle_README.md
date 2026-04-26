# LeetCode Problem 85: Maximal Rectangle

## Problem Statement
Given a 2D binary matrix filled with '0' and '1', find the largest rectangle containing only 1's. Return the area of the rectangle.

## Theory

### What is Maximal Rectangle?
This problem combines 2D matrix analysis with the largest rectangle in histogram algorithm.

### Key Concepts:
- **Height Accumulation**: Treat each row as histogram height
- **Histogram Reuse**: Use largest rectangle in histogram algorithm
- **DP Heights**: Increment height if '1', reset if '0'
- **Row-wise Processing**: Process matrix row by row

### Algorithm Strategy:
1. For each row, calculate heights (cumulative 1's)
2. Treat heights as histogram
3. Apply largest rectangle in histogram
4. Track maximum area found

## Example

### Input:
```
matrix = [
  ['1', '0', '1', '0', '0'],
  ['1', '0', '1', '1', '1'],
  ['1', '1', '1', '1', '1'],
  ['1', '0', '0', '1', '0']
]
```

### Step-by-Step:
```
Row 0: heights = [1, 0, 1, 0, 0] → max area = 1
Row 1: heights = [2, 0, 2, 1, 1] → max area = 2
Row 2: heights = [3, 1, 3, 2, 2] → max area = 6 (height 2, width 3)
Row 3: heights = [4, 0, 0, 3, 0] → max area = 4 (height 4, width 1)

Maximum = 6
```

### Output:
```
6  // Rectangle of 2x3
```

## Java Implementation

### DP + Histogram (Optimal - O(m*n) time, O(n) space):
```java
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
    Stack<Integer> stack = new Stack<>();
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
```

### How It Works:
1. For each row, maintain height array
2. If cell is '1', increment height
3. If cell is '0', reset height
4. Apply largest rectangle in histogram on heights
5. Track maximum area

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| DP + Histogram | O(m*n) | O(n) | **Best** - Optimal |
| Divide & Conquer | O(m*n) | O(m+n) | More space |
| Brute Force | O(m²*n²) | O(1) | Very slow |

## Test Cases

```java
// Test 1: Basic case
char[][] matrix1 = {
    {'1', '0', '1', '0', '0'},
    {'1', '0', '1', '1', '1'},
    {'1', '1', '1', '1', '1'},
    {'1', '0', '0', '1', '0'}
};
// Output: 6

// Test 2: Single row
char[][] matrix2 = {{'1', '1', '1'}};
// Output: 3

// Test 3: Single column
char[][] matrix3 = {{'1'}, {'1'}, {'1'}};
// Output: 3

// Test 4: All zeros
char[][] matrix4 = {{'0', '0'}, {'0', '0'}};
// Output: 0

// Test 5: All ones
char[][] matrix5 = {{'1', '1'}, {'1', '1'}};
// Output: 4
```

## Key Takeaways
- ✅ Convert 2D problem to histogram problem
- ✅ Height accumulation technique
- ✅ Reuse largest rectangle algorithm
- ✅ O(m*n) time is optimal
- ✅ Space efficient with O(n)
- ✅ Works for any rectangular shape

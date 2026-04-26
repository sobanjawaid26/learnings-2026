# LeetCode Problem 54: Spiral Matrix

## Problem Statement
Given an `m x n` matrix, return all elements of the matrix in spiral order (clockwise starting from top-left).

## Theory

### What is Spiral Matrix?
This problem requires traversing a 2D matrix in spiral order - right, down, left, up, repeat in layers.

### Key Concepts:
- **Layer by Layer**: Process matrix as concentric rectangles
- **Boundary Tracking**: Use four variables (top, bottom, left, right)
- **Direction Changes**: Right → Down → Left → Up
- **Condition Checking**: Verify boundaries before traversing each direction

### Algorithm Strategy:
1. Process outer layer: right, down, left, up
2. Shrink boundaries after each direction
3. Repeat until all elements visited
4. Handle single row/column cases

## Example

### Input:
```
matrix = [
  [1, 2, 3],
  [4, 5, 6],
  [7, 8, 9]
]
```

### Step-by-Step Spiral:
```
Initial: top=0, bottom=2, left=0, right=2

Layer 1:
Right: [1, 2, 3], top=1
Down: [6, 9], right=1
Left: [8, 7], bottom=1
Up: [4], left=1

Layer 2:
Right: [5], top=2 (no more layers)
```

### Output:
```
[1, 2, 3, 6, 9, 8, 7, 4, 5]
```

## Java Implementation

### Layer by Layer (Optimal - O(m×n) time):
```java
public java.util.List<Integer> spiralOrder(int[][] matrix) {
    java.util.List<Integer> result = new java.util.ArrayList<>();
    
    if (matrix == null || matrix.length == 0) {
        return result;
    }
    
    int rows = matrix.length;
    int cols = matrix[0].length;
    int top = 0, bottom = rows - 1;
    int left = 0, right = cols - 1;
    
    while (top <= bottom && left <= right) {
        // Traverse right
        for (int i = left; i <= right; i++) {
            result.add(matrix[top][i]);
        }
        top++;
        
        // Traverse down
        for (int i = top; i <= bottom; i++) {
            result.add(matrix[i][right]);
        }
        right--;
        
        // Traverse left (if row exists)
        if (top <= bottom) {
            for (int i = right; i >= left; i--) {
                result.add(matrix[bottom][i]);
            }
            bottom--;
        }
        
        // Traverse up (if column exists)
        if (left <= right) {
            for (int i = bottom; i >= top; i--) {
                result.add(matrix[i][left]);
            }
            left++;
        }
    }
    
    return result;
}
```

### How It Works:
1. Initialize boundaries for current layer
2. Traverse right along top row
3. Traverse down along right column
4. Check if rows remain, traverse left
5. Check if columns remain, traverse up
6. Shrink boundaries and repeat

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Layer Traversal | O(m×n) | O(1) | **Best** - Must visit all elements |

## Test Cases

```java
// Test 1: 3x3 matrix
int[][] matrix1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
// Output: [1, 2, 3, 6, 9, 8, 7, 4, 5]

// Test 2: 1x4 matrix
int[][] matrix2 = {{1, 2, 3, 4}};
// Output: [1, 2, 3, 4]

// Test 3: 3x1 matrix
int[][] matrix3 = {{1}, {2}, {3}};
// Output: [1, 2, 3]

// Test 4: 3x4 matrix
int[][] matrix4 = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
// Output: [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]

// Test 5: Single element
int[][] matrix5 = {{1}};
// Output: [1]
```

## Key Takeaways
- ✅ Track four boundaries for current layer
- ✅ Traverse in four directions: right, down, left, up
- ✅ Shrink boundaries after each complete direction
- ✅ Check boundary conditions before left/up traversal
- ✅ O(m×n) is optimal (must visit all elements)
- ✅ Handle edge cases (single row/column)

# LeetCode Problem 73: Set Matrix Zeroes

## Problem Statement
Given an `m x n` integer matrix, if an element is 0, set its entire row and column to 0 in-place. You must use O(1) space complexity (excluding output).

## Theory

### What is Set Matrix Zeroes?
This problem requires marking entire rows and columns as zero when a zero is found, with strict O(1) space constraint.

### Key Concepts:
- **First Row/Column as Markers**: Use them to store which rows/columns should be zeroed
- **Two Flags**: Track if first row/column themselves need to be zeroed
- **Three Passes**: Check, mark, and set
- **In-Place**: No extra matrix needed

### Algorithm Strategy:
1. Check if first row and column have zeros
2. Use first row/column as markers for zeros
3. Process inner matrix marking positions
4. Set zeros based on markers
5. Handle first row and column separately

## Example

### Input:
```
matrix = [
  [1, 1, 1],
  [1, 0, 1],
  [1, 1, 1]
]
```

### Step-by-Step Process:
```
Step 1: Check first row/col for zeros
firstRowZero = false
firstColZero = false

Step 2: Use first row/col as markers
Found 0 at (1,1)
Set matrix[1][0] = 0
Set matrix[0][1] = 0

Step 3: Set zeroes based on markers
For i=1: matrix[1][0]=0, set entire row to 0
For j=1: matrix[0][1]=0, set entire column to 0

Result:
[
  [1, 0, 1],
  [0, 0, 0],
  [1, 0, 1]
]
```

### Output:
```
[
  [1, 0, 1],
  [0, 0, 0],
  [1, 0, 1]
]
```

## Java Implementation

### First Row/Column Markers (Optimal - O(1) space):
```java
public void setZeroes(int[][] matrix) {
    if (matrix == null || matrix.length == 0) {
        return;
    }
    
    int rows = matrix.length;
    int cols = matrix[0].length;
    boolean firstRowZero = false;
    boolean firstColZero = false;
    
    // Check if first row and column should be zeroed
    for (int i = 0; i < rows; i++) {
        if (matrix[i][0] == 0) {
            firstColZero = true;
            break;
        }
    }
    
    for (int j = 0; j < cols; j++) {
        if (matrix[0][j] == 0) {
            firstRowZero = true;
            break;
        }
    }
    
    // Use first row and column as markers
    for (int i = 1; i < rows; i++) {
        for (int j = 1; j < cols; j++) {
            if (matrix[i][j] == 0) {
                matrix[i][0] = 0;
                matrix[0][j] = 0;
            }
        }
    }
    
    // Set zeroes based on markers
    for (int i = 1; i < rows; i++) {
        for (int j = 1; j < cols; j++) {
            if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                matrix[i][j] = 0;
            }
        }
    }
    
    // Handle first row
    if (firstRowZero) {
        for (int j = 0; j < cols; j++) {
            matrix[0][j] = 0;
        }
    }
    
    // Handle first column
    if (firstColZero) {
        for (int i = 0; i < rows; i++) {
            matrix[i][0] = 0;
        }
    }
}
```

### How It Works:
1. First, check if first row/column should be zeroed
2. Mark row/column headers based on zeros found
3. Process inner matrix and set zeros using headers
4. Finally, handle first row and column based on flags

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Markers | O(m×n) | O(1) | **Best** - Achieves constraint |
| Extra Space | O(m×n) | O(m+n) | Simpler but violates constraint |

## Test Cases

```java
// Test 1: Basic case
int[][] matrix1 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
// Output: [[1,0,1], [0,0,0], [1,0,1]]

// Test 2: Multiple zeros
int[][] matrix2 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
// Output: [[0,0,0,0], [0,4,5,0], [0,3,1,0]]

// Test 3: All zeros
int[][] matrix3 = {{0, 0}, {0, 0}};
// Output: [[0,0], [0,0]]

// Test 4: No zeros
int[][] matrix4 = {{1, 2}, {3, 4}};
// Output: [[1,2], [3,4]]

// Test 5: Single element
int[][] matrix5 = {{1}};
// Output: [[1]]
```

## Key Takeaways
- ✅ Use first row/column as markers
- ✅ Track first row/column status separately
- ✅ Three passes: check, mark, set
- ✅ O(1) space complexity
- ✅ In-place modification
- ✅ Clever space optimization

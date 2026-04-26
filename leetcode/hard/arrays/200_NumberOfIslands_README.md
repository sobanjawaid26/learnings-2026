# LeetCode Problem 200: Number of Islands

## Problem Statement
Given an `m x n` 2D grid of '1's (land) and '0's (water), count the number of islands. An island is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are surrounded by water.

## Theory

### What is Number of Islands?
This is a classic connected components problem using DFS or BFS.

### Key Concepts:
- **Connected Components**: Find all groups of connected 1's
- **DFS Exploration**: Explore each island completely
- **In-place Marking**: Mark visited cells as 0
- **Count Components**: Increment when starting new island

### Algorithm Strategy:
1. Scan all cells in grid
2. When find '1', start DFS
3. DFS marks all connected '1's as '0'
4. Increment island count
5. Continue scanning

## Example

### Input:
```
grid = [
  ['1', '1', '0', '0', '0'],
  ['1', '1', '0', '0', '0'],
  ['0', '0', '1', '0', '0'],
  ['0', '0', '0', '1', '1']
]
```

### Step-by-Step:
```
Scan (0,0): '1' found, DFS marks all connected
  DFS explores: (0,0)→(0,1)→(1,0)→(1,1)
  Grid becomes:
  [['0', '0', '0', '0', '0'],
   ['0', '0', '0', '0', '0'],
   ['0', '0', '1', '0', '0'],
   ['0', '0', '0', '1', '1']]
  count = 1

Scan (2,2): '1' found, DFS marks
  DFS explores: (2,2)
  count = 2

Scan (3,3): '1' found, DFS marks
  DFS explores: (3,3)→(3,4)
  count = 3

Result = 3 islands
```

### Output:
```
3
```

## Java Implementation

### DFS (Optimal - O(m*n) time, O(m*n) space):
```java
public int numIslands(char[][] grid) {
    if (grid == null || grid.length == 0) {
        return 0;
    }
    
    int m = grid.length;
    int n = grid[0].length;
    int count = 0;
    
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (grid[i][j] == '1') {
                dfs(grid, i, j);
                count++;
            }
        }
    }
    
    return count;
}

private void dfs(char[][] grid, int i, int j) {
    if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] == '0') {
        return;
    }
    
    grid[i][j] = '0';
    
    dfs(grid, i - 1, j); // up
    dfs(grid, i + 1, j); // down
    dfs(grid, i, j - 1); // left
    dfs(grid, i, j + 1); // right
}
```

### How It Works:
1. Iterate through all grid cells
2. When find '1', start DFS
3. DFS recursively explores all 4 directions
4. Mark visited cells as '0'
5. Increment island count
6. Continue from next unvisited '1'

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| DFS | O(m*n) | O(m*n) | **Best** - All cells visited once |
| BFS | O(m*n) | O(m*n) | Similar complexity |
| Union-Find | O(m*n*α) | O(m*n) | More complex |

## Test Cases

```java
// Test 1: Multiple islands
char[][] grid1 = {
    {'1','1','0','0','0'},
    {'1','1','0','0','0'},
    {'0','0','1','0','0'},
    {'0','0','0','1','1'}
};
// Output: 3

// Test 2: All water
char[][] grid2 = {
    {'0','0'},
    {'0','0'}
};
// Output: 0

// Test 3: All land
char[][] grid3 = {
    {'1','1'},
    {'1','1'}
};
// Output: 1

// Test 4: Single island
char[][] grid4 = {{'1'}};
// Output: 1

// Test 5: Diagonal not connected
char[][] grid5 = {
    {'1','0'},
    {'0','1'}
};
// Output: 2
```

## Key Takeaways
- ✅ DFS explores entire island efficiently
- ✅ Mark visited cells to avoid revisit
- ✅ Count each DFS call as new island
- ✅ O(m*n) time visits all cells once
- ✅ Works with 4-directional connectivity
- ✅ Can also use BFS for same complexity

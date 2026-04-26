# LeetCode Problem 289: Game of Life (Conway's Game of Life)

## Problem Statement
Given a 2D array `board` containing 0's (dead) and 1's (live), update it according to Conway's Game of Life rules:
1. Any live cell with 2-3 live neighbors survives
2. Any dead cell with exactly 3 live neighbors becomes alive
3. All other cells die or stay dead

Update the board **in-place** without extra O(m*n) space.

## Theory

### What is Conway's Game of Life?
This is a cellular automaton simulation requiring in-place state updates with encoding.

### Key Concepts:
- **State Encoding**: Use 4 states to track old/new without extra space
- **Simultaneous Update**: All cells update based on current state
- **Neighbor Counting**: Check 8 neighbors for each cell
- **In-place Modification**: Encode new state in existing cell

### State Encoding:
- 0 → 0: Dead stays dead
- 1 → 1: Live stays live
- 2 → 1: Dead becomes live
- 3 → 0: Live becomes dead

## Example

### Input:
```
board = [[0,1,0],
         [0,0,1],
         [1,1,1],
         [0,0,0]]
```

### Step-by-Step:
```
Live neighbors for each cell:

(0,0): neighbors=[1]=1, dead→dead (0)
(0,1): neighbors=[0,1,1]=2, live→live (1)
(0,2): neighbors=[0,1,1,1]=3, dead→live (2)

(1,0): neighbors=[1,1,1]=3, dead→live (2)
(1,1): neighbors=[1,0,1,1,1]=4, live→dead (3)
(1,2): neighbors=[1,1,1,1]=4, live→dead (3)

(2,0): neighbors=[0,2,0]=2, live→live (1)
(2,1): neighbors=[1,0,2,0,3]=live neighbors from old state=3, live→live (1)
(2,2): neighbors=[0,2,0]=1, live→dead (3)

After decoding (mod 2):
[[0,1,1],
 [1,0,1],
 [1,1,0]]
```

### Output:
```
[[0,1,1],
 [1,0,1],
 [1,1,0]]
```

## Java Implementation

### State Encoding (Optimal - O(m*n) time, O(1) space):
```java
public void gameOfLife(int[][] board) {
    if (board == null || board.length == 0) {
        return;
    }
    
    int m = board.length;
    int n = board[0].length;
    
    // State encoding:
    // 0 -> 0 (dead -> dead)
    // 1 -> 1 (live -> live)
    // 2 -> 1 (dead -> live)
    // 3 -> 0 (live -> dead)
    
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            int liveNeighbors = countLiveNeighbors(board, i, j);
            
            // Current state
            if (board[i][j] == 1) {
                // Live cell
                if (liveNeighbors < 2 || liveNeighbors > 3) {
                    board[i][j] = 3; // Die
                }
                // Otherwise stay alive (1)
            } else {
                // Dead cell
                if (liveNeighbors == 3) {
                    board[i][j] = 2; // Become alive
                }
            }
        }
    }
    
    // Decode states
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            board[i][j] = board[i][j] % 2;
        }
    }
}

private int countLiveNeighbors(int[][] board, int i, int j) {
    int count = 0;
    int[][] directions = {{-1,-1}, {-1,0}, {-1,1}, {0,-1}, {0,1}, {1,-1}, {1,0}, {1,1}};
    
    for (int[] dir : directions) {
        int ni = i + dir[0];
        int nj = j + dir[1];
        
        if (ni >= 0 && ni < board.length && nj >= 0 && nj < board[0].length) {
            if (board[ni][nj] == 1 || board[ni][nj] == 3) {
                count++;
            }
        }
    }
    
    return count;
}
```

### How It Works:
1. Encode next state in current cell
2. Count live neighbors (check states 1 and 3)
3. Apply Conway's rules
4. Mark 0→0, 1→1, 2→1 (dead→live), 3→0 (live→dead)
5. Decode by mod 2

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| State Encoding | O(m*n) | O(1) | **Best** - In-place |
| Copy Board | O(m*n) | O(m*n) | Uses extra space |
| Sparse Update | O(m*n) | O(1) | Same complexity |

## Test Cases

```java
// Test 1: Basic case
int[][] board1 = {{0,1,0},{0,0,1},{1,1,1},{0,0,0}};
// Output: [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]

// Test 2: Blinker pattern (oscillates)
int[][] board2 = {{0,0,0},{1,1,1},{0,0,0}};
// Output: [[0,1,0],[0,1,0],[0,1,0]]

// Test 3: Block pattern (stable)
int[][] board3 = {{1,1},{1,1}};
// Output: [[1,1],[1,1]]

// Test 4: All dead
int[][] board4 = {{0,0},{0,0}};
// Output: [[0,0],[0,0]]

// Test 5: Single cell
int[][] board5 = {{1}};
// Output: [[0]]
```

## Key Takeaways
- ✅ State encoding avoids extra space
- ✅ Count old state while updating
- ✅ Check states 1 and 3 for live neighbors
- ✅ Apply all rules simultaneously
- ✅ Decode with modulo 2
- ✅ O(1) space is optimal for in-place

/**
 * LeetCode Problem: Game of Life (Conway's)
 * Problem Number: 289
 * Difficulty: Hard
 */

public class GameOfLife {
    
    /**
     * In-place State Encoding
     * Time Complexity: O(m * n)
     * Space Complexity: O(1)
     */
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
        int[][] directions = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
        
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
    
    public static void main(String[] args) {
        GameOfLife solution = new GameOfLife();
        
        int[][] board = {{0, 1, 0}, {0, 0, 1}, {1, 1, 1}, {0, 0, 0}};
        solution.gameOfLife(board);
        
        System.out.println("Updated board:");
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}

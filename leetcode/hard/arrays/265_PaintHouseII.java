/**
 * LeetCode Problem: Paint House II
 * Problem Number: 265
 * Difficulty: Hard
 */

public class PaintHouseII {
    
    /**
     * Dynamic Programming with Space Optimization
     * Time Complexity: O(n * k)
     * Space Complexity: O(k)
     */
    public int paintHouses(int[][] costs) {
        if (costs == null || costs.length == 0) {
            return 0;
        }
        
        int n = costs.length;
        int k = costs[0].length;
        
        int[] dp = new int[k];
        int prevMin = 0, prevSecondMin = 0, prevMinIndex = -1;
        
        for (int i = 0; i < n; i++) {
            int currentMin = Integer.MAX_VALUE;
            int currentSecondMin = Integer.MAX_VALUE;
            int currentMinIndex = -1;
            
            for (int j = 0; j < k; j++) {
                int cost;
                if (j != prevMinIndex) {
                    // Use min from previous house
                    cost = costs[i][j] + prevMin;
                } else {
                    // Use second min from previous house
                    cost = costs[i][j] + prevSecondMin;
                }
                
                dp[j] = cost;
                
                if (cost < currentMin) {
                    currentSecondMin = currentMin;
                    currentMin = cost;
                    currentMinIndex = j;
                } else if (cost < currentSecondMin) {
                    currentSecondMin = cost;
                }
            }
            
            prevMin = currentMin;
            prevSecondMin = currentSecondMin;
            prevMinIndex = currentMinIndex;
        }
        
        return prevMin;
    }
    
    public static void main(String[] args) {
        PaintHouseII solution = new PaintHouseII();
        
        int[][] costs = {{1, 5, 3}, {2, 3, 4}};
        int result = solution.paintHouses(costs);
        
        System.out.println("Minimum cost: " + result);
    }
}

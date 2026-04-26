/**
 * LeetCode Problem: Burst Balloons
 * Problem Number: 312
 * Difficulty: Hard
 */

public class BurstBalloons {
    
    /**
     * Interval DP Approach (reverse thinking)
     * Time Complexity: O(n^3)
     * Space Complexity: O(n^2)
     */
    public int maxCoins(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        
        int n = nums.length;
        int[] balloons = new int[n + 2];
        
        // Add boundaries
        balloons[0] = 1;
        balloons[n + 1] = 1;
        for (int i = 0; i < n; i++) {
            balloons[i + 1] = nums[i];
        }
        
        // dp[i][j] = max coins burst balloons between i and j (not including i, j)
        int[][] dp = new int[n + 2][n + 2];
        
        // len is the distance between i and j
        for (int len = 2; len <= n + 1; len++) {
            for (int i = 0; i + len <= n + 2; i++) {
                int j = i + len;
                
                // k is the last balloon to burst between i and j
                for (int k = i + 1; k < j; k++) {
                    int coins = balloons[i] * balloons[k] * balloons[j];
                    coins += dp[i][k] + dp[k][j];
                    dp[i][j] = Math.max(dp[i][j], coins);
                }
            }
        }
        
        return dp[0][n + 1];
    }
    
    public static void main(String[] args) {
        BurstBalloons solution = new BurstBalloons();
        
        int[] nums = {3, 1, 5, 8};
        int result = solution.maxCoins(nums);
        
        System.out.println("Maximum coins: " + result);
    }
}

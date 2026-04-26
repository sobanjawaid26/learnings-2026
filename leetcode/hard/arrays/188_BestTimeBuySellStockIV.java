/**
 * LeetCode Problem: Best Time to Buy and Sell Stock IV
 * Problem Number: 188
 * Difficulty: Hard
 */

public class BestTimeBuySellStockIV {
    
    /**
     * Dynamic Programming Approach
     * Time Complexity: O(k * n)
     * Space Complexity: O(k)
     */
    public int maxProfit(int k, int[] prices) {
        if (prices == null || prices.length < 2 || k == 0) {
            return 0;
        }
        
        int n = prices.length;
        
        // If k >= n/2, can make as many transactions as we want
        if (k >= n / 2) {
            int maxProfit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) {
                    maxProfit += prices[i] - prices[i - 1];
                }
            }
            return maxProfit;
        }
        
        // dp[t][i] = max profit with at most t transactions at day i
        int[][] dp = new int[k + 1][n];
        
        for (int t = 1; t <= k; t++) {
            int maxDiff = -prices[0];
            for (int i = 1; i < n; i++) {
                dp[t][i] = Math.max(
                    dp[t][i - 1],
                    prices[i] + maxDiff
                );
                maxDiff = Math.max(
                    maxDiff,
                    dp[t - 1][i - 1] - prices[i]
                );
            }
        }
        
        return dp[k][n - 1];
    }
    
    public static void main(String[] args) {
        BestTimeBuySellStockIV solution = new BestTimeBuySellStockIV();
        
        int[] prices = {3, 2, 6, 5, 0, 3};
        int k = 2;
        int result = solution.maxProfit(k, prices);
        
        System.out.println("Maximum profit: " + result);
    }
}

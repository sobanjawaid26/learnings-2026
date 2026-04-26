/**
 * LeetCode Problem: Palindrome Partitioning II
 * Problem Number: 132
 * Difficulty: Hard
 */

public class PalindromePartitioningII {
    
    /**
     * DP with Palindrome Table
     * Time Complexity: O(n^2)
     * Space Complexity: O(n^2)
     */
    public int minCut(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int n = s.length();
        boolean[][] isPalin = new boolean[n][n];
        int[] dp = new int[n];
        
        // dp[i] = minimum cuts needed for s[0...i]
        for (int i = 0; i < n; i++) {
            dp[i] = i; // worst case: cut between each character
            
            for (int j = 0; j <= i; j++) {
                if (s.charAt(i) == s.charAt(j) && (i - j <= 1 || isPalin[j + 1][i - 1])) {
                    isPalin[j][i] = true;
                    
                    if (j == 0) {
                        dp[i] = 0; // s[0...i] is palindrome
                    } else {
                        dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                    }
                }
            }
        }
        
        return dp[n - 1];
    }
    
    public static void main(String[] args) {
        PalindromePartitioningII solution = new PalindromePartitioningII();
        
        String s = "nitin";
        int result = solution.minCut(s);
        
        System.out.println("Minimum cuts: " + result);
    }
}

/**
 * LeetCode Problem: The Skyline Problem (Alternative approach with coordinates)
 * Problem Number: 135
 * Difficulty: Hard (Candy Distribution Problem)
 */

public class CandyDistribution {
    
    /**
     * Two Pass Greedy Approach
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     */
    public int candy(int[] ratings) {
        if (ratings == null || ratings.length == 0) {
            return 0;
        }
        
        int n = ratings.length;
        int[] candies = new int[n];
        
        // Everyone gets at least 1
        for (int i = 0; i < n; i++) {
            candies[i] = 1;
        }
        
        // Left to right: if rating increases, increment candy
        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candies[i] = candies[i - 1] + 1;
            }
        }
        
        // Right to left: ensure higher rating than right
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
        }
        
        int total = 0;
        for (int candy : candies) {
            total += candy;
        }
        
        return total;
    }
    
    public static void main(String[] args) {
        CandyDistribution solution = new CandyDistribution();
        
        int[] ratings = {1, 0, 2};
        int result = solution.candy(ratings);
        
        System.out.println("Total candies: " + result);
    }
}

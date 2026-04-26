/**
 * LeetCode Problem: Russian Doll Envelopes
 * Problem Number: 354
 * Difficulty: Hard
 */

import java.util.*;

public class RussianDollEnvelopes {
    
    /**
     * Sort + Binary Search (Longest Increasing Subsequence variant)
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public int maxEnvelopes(int[][] envelopes) {
        if (envelopes == null || envelopes.length == 0) {
            return 0;
        }
        
        // Sort by width ascending, height descending
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            }
            return b[1] - a[1];
        });
        
        // Find LIS on heights
        List<Integer> tails = new ArrayList<>();
        
        for (int[] envelope : envelopes) {
            int height = envelope[1];
            
            int pos = binarySearch(tails, height);
            
            if (pos == tails.size()) {
                tails.add(height);
            } else {
                tails.set(pos, height);
            }
        }
        
        return tails.size();
    }
    
    private int binarySearch(List<Integer> tails, int target) {
        int left = 0, right = tails.size();
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (tails.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        
        return left;
    }
    
    public static void main(String[] args) {
        RussianDollEnvelopes solution = new RussianDollEnvelopes();
        
        int[][] envelopes = {{5, 4}, {6, 4}, {6, 7}, {2, 3}};
        int result = solution.maxEnvelopes(envelopes);
        
        System.out.println("Maximum envelopes: " + result);
    }
}

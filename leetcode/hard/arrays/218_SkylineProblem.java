/**
 * LeetCode Problem: Skyline Problem
 * Problem Number: 218
 * Difficulty: Hard
 */

import java.util.*;

public class SkylineProblem {
    
    /**
     * Heap-based Approach
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<List<Integer>> result = new ArrayList<>();
        if (buildings == null || buildings.length == 0) {
            return result;
        }
        
        List<int[]> events = new ArrayList<>();
        
        // Create start and end events
        for (int[] building : buildings) {
            events.add(new int[]{building[0], 0, building[2]}); // start
            events.add(new int[]{building[1], 1, building[2]}); // end
        }
        
        // Sort: x coordinate, then starts before ends
        events.sort((a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            return a[1] - b[1];
        });
        
        TreeMap<Integer, Integer> heightCount = new TreeMap<>((a, b) -> b - a);
        heightCount.put(0, 1);
        
        for (int[] event : events) {
            int x = event[0];
            int type = event[1];
            int height = event[2];
            
            if (type == 0) {
                heightCount.put(height, heightCount.getOrDefault(height, 0) + 1);
            } else {
                heightCount.put(height, heightCount.get(height) - 1);
                if (heightCount.get(height) == 0) {
                    heightCount.remove(height);
                }
            }
            
            int maxHeight = heightCount.firstKey();
            
            if (result.isEmpty() || maxHeight != result.get(result.size() - 1).get(1)) {
                result.add(Arrays.asList(x, maxHeight));
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        SkylineProblem solution = new SkylineProblem();
        
        int[][] buildings = {{0, 2, 3}, {2, 5, 3}};
        List<List<Integer>> result = solution.getSkyline(buildings);
        
        System.out.println("Skyline: " + result);
    }
}

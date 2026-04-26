/**
 * LeetCode Problem: Min Cost to Connect All Points
 * Problem Number: 1584
 * Difficulty: Hard
 */

import java.util.*;

public class MinCostConnectAllPoints {
    
    /**
     * Kruskal's Algorithm with Union-Find
     * Time Complexity: O(n^2 * log n)
     * Space Complexity: O(n^2)
     */
    public int minimumCost(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }
        
        int n = points.length;
        List<int[]> edges = new ArrayList<>();
        
        // Build all edges with Manhattan distance
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int dist = Math.abs(points[i][0] - points[j][0]) + 
                           Math.abs(points[i][1] - points[j][1]);
                edges.add(new int[]{dist, i, j});
            }
        }
        
        // Sort edges by distance
        edges.sort((a, b) -> a[0] - b[0]);
        
        // Kruskal's algorithm
        UnionFind uf = new UnionFind(n);
        int cost = 0;
        int edgeCount = 0;
        
        for (int[] edge : edges) {
            int dist = edge[0];
            int u = edge[1];
            int v = edge[2];
            
            if (uf.union(u, v)) {
                cost += dist;
                edgeCount++;
                if (edgeCount == n - 1) {
                    break;
                }
            }
        }
        
        return cost;
    }
    
    class UnionFind {
        int[] parent;
        int[] rank;
        
        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }
        
        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }
        
        boolean union(int x, int y) {
            int px = find(x);
            int py = find(y);
            
            if (px == py) {
                return false;
            }
            
            if (rank[px] < rank[py]) {
                parent[px] = py;
            } else if (rank[px] > rank[py]) {
                parent[py] = px;
            } else {
                parent[py] = px;
                rank[px]++;
            }
            
            return true;
        }
    }
    
    public static void main(String[] args) {
        MinCostConnectAllPoints solution = new MinCostConnectAllPoints();
        
        int[][] points = {{0, 0}, {2, 2}, {2, 0}};
        int result = solution.minimumCost(points);
        
        System.out.println("Minimum cost: " + result);
    }
}

# LeetCode Problem 1584: Min Cost to Connect All Points

## Problem Statement
You are given an array of points in the 2D plane `points` where `points[i] = [xi, yi]`. The cost of connecting two points `[xi, yi]` and `[xj, yj]` is the Manhattan distance between them: `|xi - xj| + |yi - yj|`. Return the minimum cost to make all points connected. All points are connected if there is exactly one simple path between any two points.

## Theory

### What is Min Cost to Connect All Points?
This is a Minimum Spanning Tree (MST) problem on a complete graph using Kruskal's algorithm.

### Key Concepts:
- **Complete Graph**: All points connected to all others
- **Manhattan Distance**: |dx| + |dy| as edge weight
- **Kruskal's Algorithm**: Sort edges, add smallest non-cycle edges
- **Union-Find**: Track connected components
- **MST Property**: n points need n-1 edges

### Algorithm Strategy:
1. Generate all edges between points
2. Calculate Manhattan distance for each edge
3. Sort edges by distance
4. Use Union-Find to detect cycles
5. Add smallest edges that don't create cycles

## Example

### Input:
```
points = [[0, 0], [2, 2], [2, 0]]
```

### Step-by-Step:
```
Generate edges:
(0,1): distance = |0-2| + |0-2| = 4
(0,2): distance = |0-2| + |0-0| = 2
(1,2): distance = |2-2| + |2-0| = 2

Sorted edges: [(2, 0, 2), (2, 1, 2), (4, 0, 1)]

Kruskal's:
1. Edge (0,2) dist=2: Connect, cost+=2
2. Edge (1,2) dist=2: Connect, cost+=2
3. All points connected, stop

Total cost = 4
```

### Output:
```
4
```

## Java Implementation

### Kruskal's Algorithm (Optimal - O(n² log n) time, O(n²) space):
```java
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
```

### How It Works:
1. Create list of all edges with distances
2. Sort edges by distance
3. Use Union-Find for cycle detection
4. For each edge:
   - If union succeeds (no cycle), add distance
   - Stop when n-1 edges added (MST complete)

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Kruskal's | O(n² log n) | O(n²) | **Best** - Sort dominates |
| Prim's | O(n² log n) | O(n²) | Similar complexity |
| Floyd-Warshall | O(n³) | O(n²) | Slower |

## Test Cases

```java
// Test 1: Basic case
int[][] points1 = {{0, 0}, {2, 2}, {2, 0}};
// Output: 4

// Test 2: Single point
int[][] points2 = {{0, 0}};
// Output: 0

// Test 3: Two points
int[][] points3 = {{0, 0}, {1, 1}};
// Output: 2

// Test 4: Square
int[][] points4 = {{0, 0}, {1, 0}, {1, 1}, {0, 1}};
// Output: 3

// Test 5: Line
int[][] points5 = {{0, 0}, {1, 0}, {2, 0}, {3, 0}};
// Output: 3
```

## Key Takeaways
- ✅ Kruskal's algorithm for MST
- ✅ Sort edges by distance
- ✅ Union-Find detects cycles
- ✅ Manhattan distance as weight
- ✅ Need n-1 edges for n points
- ✅ O(n² log n) is optimal for complete graph

# LeetCode Problem 265: Paint House II

## Problem Statement
There are n houses in a row and each house can be painted with one of k colors. The cost of painting house i with color j is `costs[i][j]`. Given that no two adjacent houses can be painted the same color, find the minimum cost to paint all houses.

## Theory

### What is Paint House II?
This is a dynamic programming problem that extends the basic paint house problem to multiple colors.

### Key Concepts:
- **DP State**: dp[j] = min cost to paint up to current house with color j
- **Adjacent Constraint**: Can't use same color as previous house
- **Space Optimization**: Only track previous house's min and second min
- **Two Minimum Tracking**: Min and second min from previous house

### Algorithm Strategy:
1. For each house, for each color:
   - If not previous min color, use previous min
   - Else use second min
2. Track current min and second min
3. Move to next house

## Example

### Input:
```
costs = [[1, 5, 3],
         [2, 3, 4]]
n=2, k=3
```

### Step-by-Step:
```
House 0 (dp = costs[0]):
  dp[0]=1, dp[1]=5, dp[2]=3
  min=1 (color 0), secondMin=3 (color 2)

House 1:
  Color 0: 2 + min(dp[1], dp[2]) = 2 + 3 = 5
  Color 1: 3 + min(dp[0], dp[2]) = 3 + 1 = 4
  Color 2: 4 + min(dp[0], dp[1]) = 4 + 1 = 5
  
  dp[0]=5, dp[1]=4, dp[2]=5
  min=4

Result = 4
```

### Output:
```
4  // Paint house 0 with color 0 (cost 1), house 1 with color 1 (cost 3)
```

## Java Implementation

### DP with Min/SecondMin (Optimal - O(n*k) time, O(k) space):
```java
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
```

### How It Works:
1. Track min and second min from previous house
2. For each color in current house:
   - If not min color, use min from previous
   - Else use second min from previous
3. Calculate new min and second min
4. Move to next house
5. Return final min

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| DP Min/SecMin | O(n*k) | O(k) | **Best** - Optimal |
| Full DP | O(n*k) | O(n*k) | More space |
| Recursive | O(k^n) | O(n) | Exponential |

## Test Cases

```java
// Test 1: Basic case
int[][] costs1 = {{1, 5, 3}, {2, 3, 4}};
// Output: 4

// Test 2: Two colors
int[][] costs2 = {{1, 2}, {1, 2}};
// Output: 3

// Test 3: Single house
int[][] costs3 = {{1, 2, 3}};
// Output: 1

// Test 4: Two houses, many colors
int[][] costs4 = {{1, 3, 2}, {4, 6, 5}};
// Output: 6

// Test 5: Increasing costs
int[][] costs5 = {{1}, {2}, {3}};
// Output: 6
```

## Key Takeaways
- ✅ Track min and second min from previous
- ✅ Avoid same color as previous house
- ✅ O(n*k) time is optimal
- ✅ O(k) space sufficient
- ✅ Handle edge case of min color
- ✅ Works for any number of colors

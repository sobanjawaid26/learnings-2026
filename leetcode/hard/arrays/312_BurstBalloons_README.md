# LeetCode Problem 312: Burst Balloons

## Problem Statement
You are given `n` balloons, indexed from 0 to n - 1. Each balloon is painted with a number on it represented by `nums[i]`. You are asked to burst all the balloons. If the balloon at index k is the last balloon you burst between balloons i and j, then you get `nums[i] * nums[k] * nums[j]` coins. If i and j are not adjacent, the coins you get is 0. Return the maximum coins you can collect by bursting the balloons wisely.

## Theory

### What is Burst Balloons?
This is a challenging interval DP problem requiring reverse thinking (thinking about which balloon to burst last).

### Key Concepts:
- **Reverse Thinking**: Think about last balloon to burst, not first
- **Interval DP**: dp[i][j] = max coins for balloons between i and j
- **Boundary Addition**: Add dummy balloons (value 1) at ends
- **Last Burst**: When k is last balloon, balloons i and j are adjacent to it

### Why Reverse Thinking?
- Forward (first to burst): Hard to track which neighbors remain
- Reverse (last to burst): When k is last, only i, k, j remain and are adjacent

## Example

### Input:
```
nums = [3, 1, 5, 8]
```

### Step-by-Step:
```
After adding boundaries:
balloons = [1, 3, 1, 5, 8, 1]
indices:    0  1  2  3  4  5

Example burst sequence:
If burst balloon 1 last (between 0 and 5):
  coins = 1 * 3 * 1 = 3 (if no other bursts yet)
  But need to solve subproblems for remaining balloons

DP approach:
  dp[0][5] = max profit bursting balloons between 0 and 5

Complex calculation considering all possible last balloons...
Result ≈ 167 (various paths)
```

### Output:
```
167  // Maximum coins achievable through optimal bursting
```

## Java Implementation

### Interval DP (Optimal - O(n³) time, O(n²) space):
```java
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
    
    // dp[i][j] = max coins burst balloons between i and j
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
```

### How It Works:
1. Add boundary balloons (value 1) at start and end
2. dp[i][j] = max coins from balloons between i and j
3. For each interval length:
   - For each starting position i:
     - Try each balloon k as last to burst
     - coins = i_val * k_val * j_val + dp[i][k] + dp[k][j]
4. Return dp[0][n+1]

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Interval DP | O(n³) | O(n²) | **Best** - Optimal |
| Memoization | O(n³) | O(n²) | Same complexity |
| Brute Force | O(n!) | O(n) | Factorial |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {3, 1, 5, 8};
// Output: 167

// Test 2: Single balloon
int[] nums2 = {9};
// Output: 9

// Test 3: Two balloons
int[] nums3 = {3, 1};
// Output: 3

// Test 4: All same
int[] nums4 = {1, 1, 1};
// Output: 4

// Test 5: Large values
int[] nums5 = {100, 50, 60};
// Output: 450000
```

## Key Takeaways
- ✅ Reverse thinking is key insight
- ✅ Add boundary balloons (value 1)
- ✅ Interval DP on balloon ranges
- ✅ k is last balloon between i and j
- ✅ When k last, i and j are neighbors to k
- ✅ O(n³) is optimal for this approach

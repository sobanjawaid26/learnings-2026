# LeetCode Problem 188: Best Time to Buy and Sell Stock IV

## Problem Statement
You are given an integer array `prices` where `prices[i]` is the price of a given stock on the i-th day, and an integer `k`. You can complete at most `k` transactions. Return the maximum profit you can get from these transactions.

## Theory

### What is Best Time to Buy and Sell Stock IV?
This problem generalizes stock trading with a transaction limit k, requiring dynamic programming.

### Key Concepts:
- **Transaction Limit**: At most k complete buy-sell pairs
- **DP State**: dp[t][i] = max profit with t transactions by day i
- **Optimization**: If k >= n/2, can do unlimited transactions
- **Greedy Fallback**: For large k, sum all positive differences

### Algorithm Strategy:
1. If k >= n/2, can do unlimited transactions
2. Otherwise, use DP with state dp[t][i]
3. For each transaction t and day i:
   - Don't sell: dp[t][i-1]
   - Sell at day i: track max(prices[i] + best_buy_state)
4. Track best buy state for optimization

## Example

### Input:
```
prices = [3, 2, 6, 5, 0, 3]
k = 2
```

### Step-by-Step:
```
Day 0: price=3
  t=1: buy at 3
  t=2: buy at 3
  
Day 1: price=2
  t=1: still buy at 2
  t=2: still buy at 2
  
Day 2: price=6
  t=1: sell at 6 → profit = 4 (buy at 2, sell at 6)
  t=2: buy at 6
  
Day 3: price=5
  t=1: max(4, 5)=5
  t=2: sell at 5 → profit = 3 + 3 = 6
  
Day 4: price=0
  t=1: max(5, 0)=5
  
Day 5: price=3
  t=1: sell at 3 → profit = max(5, 1) = 5
  t=2: sell at 3 → profit = max(6, 9) = 9

Max profit = 7 (buy at 2, sell at 6, buy at 5, sell at 5 is wrong)
Actually: buy at 2, sell at 6 (profit=4), buy at 0, sell at 3 (profit=3) = 7
```

### Output:
```
7
```

## Java Implementation

### Dynamic Programming (Optimal - O(k*n) time, O(k) space):
```java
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
```

### How It Works:
1. If k >= n/2, unlimited transactions possible
2. DP[t][i] = max profit with t transactions by day i
3. For each transaction:
   - Don't sell: take previous day profit
   - Sell at day i: use best buy state
4. MaxDiff tracks best buy opportunity for current transaction

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| DP (k < n/2) | O(k*n) | O(k) | **Best** for limited k |
| Unlimited (k >= n/2) | O(n) | O(1) | Greedy approach |
| DP (full) | O(k*n) | O(k*n) | More space |

## Test Cases

```java
// Test 1: Basic case
int[] prices1 = {3, 2, 6, 5, 0, 3};
int k1 = 2;
// Output: 7

// Test 2: Single transaction
int[] prices2 = {2, 4, 1};
int k2 = 1;
// Output: 2

// Test 3: k >= n/2 (unlimited)
int[] prices3 = {3, 2, 6, 5, 0, 3};
int k3 = 3;
// Output: 7

// Test 4: No profit possible
int[] prices4 = {5, 4, 3, 2, 1};
int k4 = 2;
// Output: 0

// Test 5: k = 0
int[] prices5 = {1, 2, 3, 4, 5};
int k5 = 0;
// Output: 0
```

## Key Takeaways
- ✅ Recognize when k >= n/2 (unlimited transactions)
- ✅ DP state tracks transactions and days
- ✅ MaxDiff optimization reduces space
- ✅ Handle edge cases (k=0, small k)
- ✅ O(k*n) is optimal for limited transactions
- ✅ Greedy fallback for large k

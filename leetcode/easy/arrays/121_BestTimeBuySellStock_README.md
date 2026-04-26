# LeetCode Problem 121: Best Time to Buy and Sell Stock

## Problem Statement
Given an array `prices` where `prices[i]` is the price of a given stock on day `i`, find the maximum profit you can achieve by buying and selling the stock once. You must buy before you sell. If no profit can be made, return 0.

## Theory

### What is Best Time to Buy and Sell Stock?
This problem requires finding the best pair of buy and sell days to maximize profit. The constraint is that the buy day must come before the sell day.

### Key Concepts:
- **Buy Before Sell**: The buy transaction must occur at an earlier index than the sell transaction
- **Minimum Price Tracking**: Keep track of the lowest price seen so far
- **Maximum Profit Calculation**: For each price, calculate profit if we sell at that price
- **Greedy Approach**: At each step, we try to maximize profit with the minimum price seen so far

### Why This Works:
1. We want to buy low and sell high
2. For each day, we calculate profit if we sell on that day
3. To maximize this profit, we need the minimum price before that day
4. Single pass gives us both minimum price tracking and profit calculation

## Example

### Input:
```
prices = [7, 1, 5, 3, 6, 4]
```

### Day-by-Day Analysis:
```
Day 0: price=7, minPrice=7, profit=0
Day 1: price=1, profit=1-7=-6, maxProfit=0, minPrice=1
Day 2: price=5, profit=5-1=4, maxProfit=4, minPrice=1
Day 3: price=3, profit=3-1=2, maxProfit=4, minPrice=1
Day 4: price=6, profit=6-1=5, maxProfit=5, minPrice=1
Day 5: price=4, profit=4-1=3, maxProfit=5, minPrice=1
```

### Output:
```
5  // Buy on day 1 at price 1, sell on day 4 at price 6
    // Profit = 6 - 1 = 5
```

## Java Implementation

### Single Pass Approach (Optimal - O(n) time, O(1) space):
```java
public int maxProfit(int[] prices) {
    if (prices == null || prices.length < 2) {
        return 0;
    }
    
    int minPrice = prices[0];
    int maxProfit = 0;
    
    for (int i = 1; i < prices.length; i++) {
        int profit = prices[i] - minPrice;
        maxProfit = Math.max(maxProfit, profit);
        minPrice = Math.min(minPrice, prices[i]);
    }
    
    return maxProfit;
}
```

### How It Works:
1. Initialize `minPrice` with first element and `maxProfit` to 0
2. Iterate from day 1 to end
3. Calculate potential profit if we sell today (price - minPrice)
4. Update maximum profit if current profit is better
5. Update minimum price if current price is lower
6. Return the maximum profit found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Single Pass | O(n) | O(1) | **Best** - Optimal solution |
| Brute Force | O(n²) | O(1) | Check all pairs, much slower |
| Dynamic Programming | O(n) | O(n) | Overkill for this problem |

## Test Cases

```java
// Test 1: Normal case with profit opportunity
int[] prices1 = {7, 1, 5, 3, 6, 4};
// Output: 5 (buy at 1, sell at 6)

// Test 2: Decreasing prices (no profit)
int[] prices2 = {7, 6, 4, 3, 1};
// Output: 0 (no profit possible)

// Test 3: Increasing prices (max profit)
int[] prices3 = {1, 2, 3, 4, 5};
// Output: 4 (buy at 1, sell at 5)

// Test 4: Single element
int[] prices4 = {2, 4, 1};
// Output: 2 (buy at 2, sell at 4)
```

## Key Takeaways
- ✅ Track minimum price seen so far as you iterate
- ✅ Calculate profit at each step using current price - min price
- ✅ Update maximum profit whenever a better profit is found
- ✅ Single pass solution achieves O(n) time with O(1) space
- ✅ Buy day must be before sell day (handled by iteration order)

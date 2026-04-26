# LeetCode Problem 135: Candy Distribution

## Problem Statement
There are n children standing in a line. Each child is assigned a rating value given in the array `ratings`. You are giving candies to these children such that:
1. Each child must receive at least one candy
2. Children with a higher rating than their neighbors must get more candies

Return the minimum number of candies you need to distribute.

## Theory

### What is Candy Distribution?
This problem requires distributing candies based on comparative ratings using greedy approach.

### Key Concepts:
- **Two Pass Greedy**: Left-to-right, then right-to-left
- **Local Constraints**: Each child needs at least 1 candy
- **Neighbor Comparison**: Must respect both neighbors
- **Optimal Assignment**: Minimum candies for all constraints

### Algorithm Strategy:
1. Initialize all children with 1 candy
2. Left pass: if rating > left neighbor, increment candy
3. Right pass: if rating > right neighbor, take max
4. Sum all candies

## Example

### Input:
```
ratings = [1, 0, 2]
```

### Step-by-Step:
```
Initial: candies = [1, 1, 1]

Left to right pass:
i=1: ratings[1]=0 < ratings[0]=1, skip
i=2: ratings[2]=2 > ratings[1]=0, candies[2]=2
     candies = [1, 1, 2]

Right to left pass:
i=1: ratings[1]=0 < ratings[2]=2, skip
i=0: ratings[0]=1 > ratings[1]=0, candies[0]=max(1,2)=2
     candies = [2, 1, 2]

Total = 2 + 1 + 2 = 5
```

### Output:
```
5
```

## Java Implementation

### Two Pass Greedy (Optimal - O(n) time, O(n) space):
```java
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
```

### How It Works:
1. Each child starts with 1 candy
2. Scan left-to-right: increase candy if rating > left
3. Scan right-to-left: take max if rating > right
4. Two passes ensure all constraints met
5. Sum all candies

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pass Greedy | O(n) | O(n) | **Best** - Optimal |
| One Pass | O(n) | O(1) | Uses constant space |
| Brute Force | O(n²) | O(n) | Very slow |

## Test Cases

```java
// Test 1: Basic case
int[] ratings1 = {1, 0, 2};
// Output: 5

// Test 2: Increasing
int[] ratings2 = {1, 2, 3};
// Output: 6

// Test 3: Decreasing
int[] ratings3 = {3, 2, 1};
// Output: 6

// Test 4: Valley shape
int[] ratings4 = {1, 2, 3, 2, 1};
// Output: 9

// Test 5: Single child
int[] ratings5 = {5};
// Output: 1
```

## Key Takeaways
- ✅ Two pass ensures all constraints
- ✅ Initialize with 1 candy each
- ✅ Left pass handles left comparison
- ✅ Right pass handles right comparison
- ✅ Take max when updating right pass
- ✅ O(n) time, O(n) space optimal

# LeetCode Problem 560: Subarray Sum Equals K

## Problem Statement
Given an array of integers `nums` and an integer `k`, return the total number of subarrays whose sum equals `k`.

## Theory

### What is Subarray Sum Equals K?
This problem counts all contiguous subarrays that sum to a target value, using prefix sums for efficiency.

### Key Concepts:
- **Prefix Sum**: Cumulative sum from start to current position
- **Prefix Difference**: If prefixSum[j] - prefixSum[i] = k, subarray (i, j] sums to k
- **Hash Map**: Store frequency of prefix sums for quick lookup
- **Rearrangement**: prefixSum - k tells us what prefix sum we need

### Algorithm Strategy:
1. Use hash map to store prefix sum frequencies
2. Track cumulative sum as we iterate
3. For each position, check if (prefixSum - k) exists in map
4. Add its frequency to count
5. Update map with current prefix sum

## Example

### Input:
```
nums = [1, 1, 1]
k = 2
```

### Step-by-Step:
```
map = {0: 1}
prefixSum = 0, count = 0

i=0: num=1
  prefixSum = 1
  Check if (1-2)=-1 in map? No
  map = {0:1, 1:1}

i=1: num=1
  prefixSum = 2
  Check if (2-2)=0 in map? Yes, count += 1
  map = {0:1, 1:1, 2:1}

i=2: num=1
  prefixSum = 3
  Check if (3-2)=1 in map? Yes, count += 1
  map = {0:1, 1:1, 2:1, 3:1}

Result: count = 2
Subarrays: [1,1] at indices (0,1), [1,1] at indices (1,2)
```

### Output:
```
2  // Two subarrays sum to 2
```

## Java Implementation

### Prefix Sum with Hash Map (Optimal - O(n) time):
```java
public int subarraySum(int[] nums, int k) {
    java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
    map.put(0, 1);
    
    int count = 0;
    int prefixSum = 0;
    
    for (int num : nums) {
        prefixSum += num;
        
        // Check if (prefixSum - k) exists
        if (map.containsKey(prefixSum - k)) {
            count += map.get(prefixSum - k);
        }
        
        // Add current prefixSum to map
        map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
    }
    
    return count;
}
```

### How It Works:
1. Initialize map with {0: 1} for prefix sum 0
2. Iterate through array maintaining cumulative sum
3. Check if (prefixSum - k) exists in map
4. Add its count to total
5. Update map with current prefix sum frequency

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Prefix Sum + Hash Map | O(n) | O(n) | **Best** - Single pass |
| Brute Force | O(n²) | O(1) | Check all subarrays |
| Prefix Array | O(n) | O(n) | Uses array instead of map |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {1, 1, 1};
int k1 = 2;
// Output: 2

// Test 2: Single element
int[] nums2 = {1};
int k2 = 1;
// Output: 1

// Test 3: No subarrays
int[] nums3 = {1, 2, 3};
int k3 = 10;
// Output: 0

// Test 4: Negative numbers
int[] nums4 = {1, -1, 1, 1};
int k4 = 1;
// Output: 3

// Test 5: Zero target
int[] nums5 = {1, -1, 1, -1};
int k5 = 0;
// Output: 4
```

## Key Takeaways
- ✅ Use prefix sums for efficient counting
- ✅ Hash map stores prefix sum frequencies
- ✅ If prefixSum[j] - prefixSum[i] = k, subarray sums to k
- ✅ O(n) time with O(n) space
- ✅ Initialize map with {0: 1}
- ✅ Works with negative numbers
- ✅ Elegant mathematical approach

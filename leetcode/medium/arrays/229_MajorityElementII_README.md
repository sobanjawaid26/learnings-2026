# LeetCode Problem 229: Majority Element II

## Problem Statement
Given an integer array of size `n`, find all elements that appear more than `⌊n/3⌋` times. You must write an algorithm that runs in O(n) time and uses only O(1) extra space (excluding the output list).

## Theory

### What is Majority Element II?
This problem extends majority element to finding all elements appearing more than n/3 times, requiring multiple candidates.

### Key Concepts:
- **Maximum Candidates**: At most 2 elements can appear > n/3 times (pigeonhole principle)
- **Boyer-Moore Generalized**: Track multiple candidates with voting
- **Two Pass Approach**: Find candidates, then verify counts
- **Space Constraint**: O(1) space excluding output

### Mathematical Insight:
If an element appears > n/3 times, there can be at most 2 such elements:
- If 3 elements each appeared > n/3, total > n (impossible)
- So at most 2 candidates possible

## Example

### Input:
```
nums = [3, 2, 3]
```

### Step-by-Step:
```
n = 3, threshold = 3/3 = 1

Pass 1 - Find candidates:
num=3: candidate1=3, count1=1
num=2: candidate2=2, count2=1
num=3: num==candidate1, count1=2

After Pass 1: candidate1=3, candidate2=2

Pass 2 - Verify:
count1=0, count2=0
num=3: count1=1
num=2: count2=1
num=3: count1=2

count1=2 > 1? Yes, add 3
count2=1 > 1? No

Result: [3]
```

### Output:
```
[3]  // 3 appears 2 times, more than 3/3=1
```

## Java Implementation

### Boyer-Moore Generalized (Optimal - O(n) time, O(1) space):
```java
public java.util.List<Integer> majorityElement(int[] nums) {
    java.util.List<Integer> result = new java.util.ArrayList<>();
    if (nums == null || nums.length == 0) {
        return result;
    }
    
    int candidate1 = 0, candidate2 = 0;
    int count1 = 0, count2 = 0;
    
    // First pass: find candidates
    for (int num : nums) {
        if (num == candidate1) {
            count1++;
        } else if (num == candidate2) {
            count2++;
        } else if (count1 == 0) {
            candidate1 = num;
            count1 = 1;
        } else if (count2 == 0) {
            candidate2 = num;
            count2 = 1;
        } else {
            count1--;
            count2--;
        }
    }
    
    // Second pass: verify candidates
    count1 = 0;
    count2 = 0;
    for (int num : nums) {
        if (num == candidate1) count1++;
        else if (num == candidate2) count2++;
    }
    
    if (count1 > nums.length / 3) {
        result.add(candidate1);
    }
    if (count2 > nums.length / 3) {
        result.add(candidate2);
    }
    
    return result;
}
```

### How It Works:
1. First pass: find up to 2 candidates using voting
2. When count reaches 0, start new candidate
3. Different numbers cancel votes
4. Second pass: verify candidates meet threshold
5. Add those with count > n/3 to result

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Voting Algorithm | O(n) | O(1) | **Best** - Meets constraints |
| Hash Map | O(n) | O(n) | Uses extra space |
| Sorting | O(n log n) | O(1) | Slower |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {3, 2, 3};
// Output: [3]

// Test 2: Two candidates
int[] nums2 = {1, 1, 1, 2, 2, 2, 3, 3, 3};
// Output: [1, 2] (both appear 3 times, more than 9/3=3)

// Test 3: No elements
int[] nums3 = {1, 2, 3, 4, 5};
// Output: [] (empty)

// Test 4: Single element
int[] nums4 = {1};
// Output: [1]

// Test 5: All same
int[] nums5 = {0, 0, 0};
// Output: [0]
```

## Key Takeaways
- ✅ Maximum 2 candidates for > n/3 threshold
- ✅ Boyer-Moore voting for multiple candidates
- ✅ Two pass: find candidates, verify
- ✅ O(n) time with O(1) space
- ✅ Handles all edge cases
- ✅ Generalizes to n/k threshold

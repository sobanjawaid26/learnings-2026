# LeetCode Problem 169: Majority Element

## Problem Statement
Given an array `nums` of size `n`, find and return the majority element. The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.

## Theory

### What is Majority Element?
This problem requires finding the element that appears more than n/2 times in an array. The element appears at least once more than all others combined.

### Key Concepts:
- **Majority Criterion**: Element must appear more than n/2 times
- **Boyer-Moore Voting Algorithm**: Elegant and optimal solution
- **Candidate Tracking**: Track potential candidate and its count
- **Cancellation Principle**: Different elements cancel each other out

### How Boyer-Moore Voting Works:
Think of it as voting: each occurrence of the candidate adds 1 vote, others subtract 1
1. If candidate gets 0 votes, pick a new candidate
2. For majority element (appears > n/2 times), it will survive
3. After one pass, the remaining candidate is the majority element

## Example

### Input:
```
nums = [3, 2, 3]
```

### Step-by-Step Process:
```
count=0, candidate=0
num=3: count=0, candidate=3, count=1
num=2: count=1, candidate=3, count=0
num=3: count=0, candidate=3, count=1

Return: 3
```

### Example 2:
```
nums = [2, 2, 1, 1, 1, 2, 2]
```

```
count=0, candidate=0
num=2: count=0, candidate=2, count=1
num=2: count=1, candidate=2, count=2
num=1: count=2, candidate=2, count=1
num=1: count=1, candidate=2, count=0
num=1: count=0, candidate=1, count=1
num=2: count=1, candidate=1, count=0
num=2: count=0, candidate=2, count=1

Return: 2
```

### Output:
```
3  for [3, 2, 3]
2  for [2, 2, 1, 1, 1, 2, 2]
```

## Java Implementation

### Boyer-Moore Voting Algorithm (Optimal - O(n) time, O(1) space):
```java
public int majorityElement(int[] nums) {
    int candidate = 0;
    int count = 0;
    
    for (int num : nums) {
        if (count == 0) {
            candidate = num;
        }
        count += (num == candidate) ? 1 : -1;
    }
    
    return candidate;
}
```

### How It Works:
1. Initialize `candidate` and `count` to 0
2. For each number:
   - If `count == 0`, pick current number as candidate
   - If number matches candidate, increment count
   - If number differs, decrement count (vote cancellation)
3. Majority element survives the voting process
4. Return the candidate

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Boyer-Moore | O(n) | O(1) | **Best** - Elegant and optimal |
| Hash Map | O(n) | O(n) | Uses extra space |
| Sorting | O(n log n) | O(1) | Slower time complexity |

## Test Cases

```java
// Test 1: Simple case
int[] nums1 = {3, 2, 3};
// Output: 3

// Test 2: More complex
int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
// Output: 2

// Test 3: Single element
int[] nums3 = {1};
// Output: 1

// Test 4: Two elements
int[] nums4 = {1, 1};
// Output: 1

// Test 5: Almost equal
int[] nums5 = {1, 2, 3, 3};
// Output: 3 (appears 2 times out of 4, which is > 4/2)
```

## Key Takeaways
- ✅ Boyer-Moore voting algorithm is elegant
- ✅ Treats elements like votes canceling each other
- ✅ Majority element always survives
- ✅ O(n) time with O(1) space - optimal solution
- ✅ Works when majority element is guaranteed to exist

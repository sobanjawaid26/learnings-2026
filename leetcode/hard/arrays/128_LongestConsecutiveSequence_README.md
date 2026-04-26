# LeetCode Problem 128: Longest Consecutive Sequence

## Problem Statement
Given an unsorted array of integers `nums`, return the length of the longest consecutive elements sequence. The sequence must be consecutive integers, but you can rearrange the array. You must write an algorithm that runs in O(n) time.

## Theory

### What is Longest Consecutive Sequence?
This problem finds the longest run of consecutive numbers in an unordered array.

### Key Concepts:
- **Set Lookup**: O(1) membership check
- **Sequence Start**: Only count from sequence start
- **O(n) Time**: Each element visited once
- **Space Tradeoff**: Use set for O(n) time

### Algorithm Strategy:
1. Convert array to set for O(1) lookup
2. For each number, check if it's sequence start
3. Only proceed if num-1 not in set
4. Count consecutive numbers from start
5. Track maximum length

## Example

### Input:
```
nums = [100, 4, 200, 1, 3, 2]
```

### Step-by-Step:
```
Set: {1, 2, 3, 4, 100, 200}

Check 100: 99 not in set, start sequence
  100 → no 101
  Length = 1

Check 4: 3 in set, skip
Check 200: 199 not in set, start sequence
  200 → no 201
  Length = 1

Check 1: 0 not in set, start sequence
  1 → 2 ✓ → 3 ✓ → 4 ✓ → no 5
  Length = 4

Check 3: 2 in set, skip
Check 2: 1 in set, skip

Maximum = 4  // [1, 2, 3, 4]
```

### Output:
```
4
```

## Java Implementation

### Set-based (Optimal - O(n) time, O(n) space):
```java
public int longestConsecutive(int[] nums) {
    if (nums == null || nums.length == 0) {
        return 0;
    }
    
    Set<Integer> numSet = new HashSet<>(Arrays.asList(
        Arrays.stream(nums).boxed().toArray(Integer[]::new)
    ));
    
    int maxLength = 0;
    
    for (int num : numSet) {
        // Only start counting from sequence start
        if (!numSet.contains(num - 1)) {
            int currentNum = num;
            int currentLength = 1;
            
            while (numSet.contains(currentNum + 1)) {
                currentNum++;
                currentLength++;
            }
            
            maxLength = Math.max(maxLength, currentLength);
        }
    }
    
    return maxLength;
}
```

### How It Works:
1. Convert array to HashSet for O(1) lookup
2. For each number in set:
   - Skip if previous number exists (not start)
   - Otherwise, count consecutive sequence
   - Count length of consecutive numbers
3. Track maximum length found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| HashSet | O(n) | O(n) | **Best** - Meets constraint |
| Sorting | O(n log n) | O(1) | Slower |
| Union-Find | O(n) | O(n) | More complex |

## Test Cases

```java
// Test 1: Basic case
int[] nums1 = {100, 4, 200, 1, 3, 2};
// Output: 4

// Test 2: Already consecutive
int[] nums2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
// Output: 9

// Test 3: Single element
int[] nums3 = {1};
// Output: 1

// Test 4: No consecutive
int[] nums4 = {9, 1,4, 7, 3};
// Output: 1

// Test 5: Duplicates
int[] nums5 = {1, 1, 1, 2, 3};
// Output: 3
```

## Key Takeaways
- ✅ Set enables O(n) solution
- ✅ Only start from sequence beginning
- ✅ Skip if num-1 exists
- ✅ Count from sequence start efficiently
- ✅ O(n) time is optimal
- ✅ Duplicates handled by set

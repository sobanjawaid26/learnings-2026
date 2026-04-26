# LeetCode Problem 26: Remove Duplicates from Sorted Array

## Problem Statement
Given an integer array `nums` sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. Return the number of unique elements. Modify the array in-place.

## Theory

### What is Remove Duplicates?
This problem requires removing duplicate elements from a sorted array while maintaining the order. The key is to do this in-place without using extra space.

### Key Concepts:
- **Two Pointer Technique**: Use one pointer to iterate through the array and another to track where to place unique elements
- **In-Place Modification**: We don't create a new array; we modify the existing one
- **Sorted Array Advantage**: Duplicates are always adjacent, so we just compare consecutive elements
- **Return Value**: We return the count of unique elements, not the array itself

### How Two Pointer Works:
1. First pointer (`i`) traverses the entire array
2. Second pointer (`k`) tracks where to place the next unique element
3. When we find a different element, we place it at position `k` and increment `k`
4. `k` represents the length of the array with unique elements only

## Example

### Input:
```
nums = [1, 1, 2, 2, 3]
```

### Step-by-Step Process:
```
Step 1: k=1, i=1, nums[1]=1, nums[0]=1 (duplicate, skip)
Step 2: k=1, i=2, nums[2]=2, nums[0]=1 (different, place 2 at k=1, k++)
Step 3: k=2, i=3, nums[3]=2, nums[2]=2 (duplicate, skip)
Step 4: k=2, i=4, nums[4]=3, nums[3]=2 (different, place 3 at k=2, k++)

Result: nums = [1, 2, 3, _, _]  (underscore = don't care)
Return: 3
```

### Output:
```
3  // The first 3 elements are [1, 2, 3]
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time, O(1) space):
```java
public int removeDuplicates(int[] nums) {
    if (nums.length == 0) return 0;
    
    int k = 1; // k tracks position for next unique element
    
    for (int i = 1; i < nums.length; i++) {
        if (nums[i] != nums[i - 1]) {
            nums[k] = nums[i];
            k++;
        }
    }
    
    return k;
}
```

### How It Works:
1. Initialize `k = 1` (first element is always unique)
2. Iterate from index 1 to end
3. If current element differs from previous, it's unique
4. Place unique element at position `k` and increment `k`
5. Return `k` which is the count of unique elements

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - No extra space, single pass |
| Using HashSet | O(n) | O(n) | Uses extra space to store unique elements |

## Test Cases

```java
// Test 1: Basic case with duplicates
int[] nums1 = {1, 1, 2};
// Output: 2 (Array becomes [1, 2, _])

// Test 2: No duplicates
int[] nums2 = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
// Output: 5 (Array becomes [0, 1, 2, 3, 4, _, _, _, _, _])

// Test 3: All same elements
int[] nums3 = {1, 1, 1, 1};
// Output: 1 (Array becomes [1, _, _, _])

// Test 4: Single element
int[] nums4 = {5};
// Output: 1 (Array becomes [5])
```

## Key Takeaways
- ✅ Two Pointer technique is optimal for in-place modifications
- ✅ Sorted array helps identify duplicates easily
- ✅ Compare with previous element to detect uniqueness
- ✅ O(1) space complexity is achieved by in-place modification
- ✅ Return the count, not the modified array

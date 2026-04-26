# LeetCode Problem 42: Trapping Rain Water

## Problem Statement
Given `n` non-negative integers representing an elevation map where the width of each bar is 1, compute how much water it can trap after raining.

## Theory

### What is Trapping Rain Water?
This problem calculates the volume of water that can be trapped between elevation bars after rain, like a histogram with valleys.

### Key Concepts:
- **Water Level**: Determined by min(leftMax, rightMax) at each position
- **Trapped Water**: max(0, waterLevel - height[i])
- **Two Pointers**: Track max heights from left and right
- **Greedy Choice**: Move pointer with smaller height

### How Algorithm Works:
1. Use two pointers from both ends
2. Track maximum height seen from each side
3. Water level at position is limited by smaller max height
4. Calculate trapped water and move inward

## Example

### Input:
```
height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]
```

### Visual:
```
      |
    | |
  | | |
| | | |
---------

Index:  0 1 2 3 4 5 6 7 8 9 10 11
Height: 0 1 0 2 1 0 1 3 2 1 2  1
```

### Step-by-Step:
```
left=0, right=11
height[0]=0 < height[11]=1, leftMax=0
  water += max(0, 0-0) = 0, left++

left=1, right=11
height[1]=1 < height[11]=1, leftMax=1
  water += max(0, 1-1) = 0, left++

left=2, right=11
height[2]=0 < height[11]=1, leftMax=1
  water += max(0, 1-0) = 1, left++

... continue ...

Total water trapped: 6
```

### Output:
```
6  // Units of water trapped
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time, O(1) space):
```java
public int trap(int[] height) {
    if (height == null || height.length < 3) {
        return 0;
    }
    
    int left = 0, right = height.length - 1;
    int leftMax = 0, rightMax = 0;
    int water = 0;
    
    while (left < right) {
        if (height[left] < height[right]) {
            if (height[left] >= leftMax) {
                leftMax = height[left];
            } else {
                water += leftMax - height[left];
            }
            left++;
        } else {
            if (height[right] >= rightMax) {
                rightMax = height[right];
            } else {
                water += rightMax - height[right];
            }
            right--;
        }
    }
    
    return water;
}
```

### How It Works:
1. Move pointer with smaller height
2. Update max from that side
3. Calculate water trapped if height < max
4. Accumulate water trapped
5. Continue until pointers meet

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - Optimal solution |
| Prefix/Suffix Arrays | O(n) | O(n) | Uses extra space |
| Stack | O(n) | O(n) | More complex |

## Test Cases

```java
// Test 1: Basic case
int[] height1 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
// Output: 6

// Test 2: Single peak
int[] height2 = {3, 0, 2};
// Output: 2

// Test 3: No water trapped
int[] height3 = {3, 2, 1};
// Output: 0

// Test 4: All same height
int[] height4 = {2, 2, 2};
// Output: 0

// Test 5: Two peaks
int[] height5 = {4, 2, 0, 3, 2, 5};
// Output: 9
```

## Key Takeaways
- ✅ Water trapped = min(leftMax, rightMax) - height
- ✅ Two pointers move from ends
- ✅ Always move pointer with smaller height
- ✅ O(n) time with O(1) space
- ✅ Water level determined by shorter barrier
- ✅ Elegant and efficient solution

## Geometric Intuition

Water trapped at each position depends on:
- Highest barrier on its left
- Highest barrier on its right
- Current height
- Water level = min(leftMax, rightMax)
- Trapped = max(0, waterLevel - height)

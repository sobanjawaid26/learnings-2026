# LeetCode Problem 11: Container With Most Water

## Problem Statement
Given an integer array `height` of length `n`, find two lines that together with the x-axis form a container containing the most water. Return the maximum area of water a container can store.

## Theory

### What is Container With Most Water?
This problem requires finding two vertical lines that can hold the maximum amount of water. The area is determined by the distance between lines and the minimum height.

### Key Concepts:
- **Area Calculation**: Area = width × min(height[left], height[right])
- **Two Pointer**: Start from widest container, move inward
- **Greedy Choice**: Always move the pointer with smaller height
- **Intuition**: Moving away from larger height can only decrease area

### Why Move Smaller Height:
1. Width decreases as we move pointers closer
2. Area depends on min(left_height, right_height)
3. Moving the larger height pointer can't increase area (width smaller, height still capped by smaller)
4. Moving the smaller height pointer might increase area (might find taller line)

## Example

### Input:
```
height = [1, 8, 6, 2, 5, 4, 8, 3, 7]
```

### Step-by-Step Process:
```
Indices: 0  1  2  3  4  5  6  7  8
Heights: 1  8  6  2  5  4  8  3  7

left=0, right=8: area = 8 × min(1,7) = 8 × 1 = 8, maxArea=8
height[0]=1 < height[8]=7, move left++

left=1, right=8: area = 7 × min(8,7) = 7 × 7 = 49, maxArea=49
height[1]=8 > height[8]=7, move right--

left=1, right=7: area = 6 × min(8,3) = 6 × 3 = 18, maxArea=49
height[1]=8 > height[7]=3, move right--

left=1, right=6: area = 5 × min(8,8) = 5 × 8 = 40, maxArea=49
height[1]=8 = height[6]=8, move right--

left=1, right=5: area = 4 × min(8,4) = 4 × 4 = 16, maxArea=49
height[1]=8 > height[5]=4, move right--

... continue until left >= right
```

### Output:
```
49  // Between index 1 and 8: width=7, height=min(8,7)=7, area=49
```

## Java Implementation

### Two Pointer Approach (Optimal - O(n) time):
```java
public int maxArea(int[] height) {
    int maxArea = 0;
    int left = 0;
    int right = height.length - 1;
    
    while (left < right) {
        // Calculate area with current left and right
        int width = right - left;
        int h = Math.min(height[left], height[right]);
        int area = width * h;
        maxArea = Math.max(maxArea, area);
        
        // Move the pointer with smaller height
        if (height[left] < height[right]) {
            left++;
        } else {
            right--;
        }
    }
    
    return maxArea;
}
```

### How It Works:
1. Initialize pointers at both ends
2. Calculate area as: width × minimum height
3. Update maximum area
4. Move pointer pointing to smaller height
5. Continue until pointers meet
6. Return maximum area found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - Single pass |
| Brute Force | O(n²) | O(1) | Check all pairs, much slower |

## Test Cases

```java
// Test 1: Example case
int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
// Output: 49 (width=7, height=7)

// Test 2: Two elements
int[] height2 = {1, 1};
// Output: 1 (width=1, height=1)

// Test 3: Decreasing heights
int[] height3 = {4, 3, 2, 1};
// Output: 6 (indices 0,1: width=1, height=3)

// Test 4: Increasing heights
int[] height4 = {1, 2, 3, 4};
// Output: 4 (indices 2,3: width=1, height=3)

// Test 5: Large container in middle
int[] height5 = {1, 2, 4, 3, 2, 1};
// Output: 8 (indices 1,2: width=1, height=4)
```

## Key Takeaways
- ✅ Two pointers from opposite ends
- ✅ Area = width × min(height[left], height[right])
- ✅ Always move pointer with smaller height
- ✅ Greedy approach proves optimal
- ✅ O(n) time with single pass
- ✅ Trade-off between width and height

## Geometric Intuition

Imagine pouring water:
- Wider container holds more if heights allow
- Container height limited by shorter wall
- Moving away from higher wall can't help
- Moving toward potentially higher wall might help

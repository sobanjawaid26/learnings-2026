# LeetCode Problem 84: Largest Rectangle in Histogram

## Problem Statement
Given an array of integers `heights` representing the histogram's bar heights where the width of each bar is 1, return the area of the largest rectangle that can be formed in the histogram.

## Theory

### What is Largest Rectangle in Histogram?
This is a classic problem finding the maximum rectangular area that can fit in a histogram.

### Key Concepts:
- **Stack Monotonic**: Maintain increasing order of heights
- **Height as Base**: For each height, find widest span possible
- **Left-Right Expansion**: Height extends left until shorter bar
- **O(n) Solution**: Each element pushed/popped once

### Algorithm Strategy:
1. Use stack to store bar indices
2. For each bar:
   - While current < top, pop and calculate area
   - Width extends from current to last unpopped
3. After loop, pop remaining bars
4. Track maximum area

## Example

### Input:
```
heights = [2, 1, 5, 6, 2, 3]
```

### Step-by-Step:
```
Index:   0  1  2  3  4  5
Heights: 2  1  5  6  2  3

Process:
i=0: stack=[], push 0 → stack=[0]
i=1: 1<2, pop 0 → height=2, width=1, area=2
     stack=[], push 1 → stack=[1]
i=2: 5>1, push 2 → stack=[1,2]
i=3: 6>5, push 3 → stack=[1,2,3]
i=4: 2<6, pop 3 → height=6, width=1, area=6
     2<5, pop 2 → height=5, width=2, area=10 ✓
     2>1, push 4 → stack=[1,4]
i=5: 3>2, push 5 → stack=[1,4,5]
End: process remaining
     pop 5 → height=3, width=2, area=6
     pop 4 → height=2, width=3, area=6
     pop 1 → height=1, width=5, area=5

Max area = 10
```

### Output:
```
10  // Rectangle of height 5 and width 2
```

## Java Implementation

### Stack-based Approach (Optimal - O(n) time, O(n) space):
```java
public int largestRectangleArea(int[] heights) {
    if (heights == null || heights.length == 0) {
        return 0;
    }
    
    Stack<Integer> stack = new Stack<>();
    int maxArea = 0;
    int index = 0;
    
    while (index < heights.length) {
        // If current bar is higher than stack top, push
        if (stack.isEmpty() || heights[index] >= heights[stack.peek()]) {
            stack.push(index);
            index++;
        } else {
            // Pop and calculate area
            int height = heights[stack.pop()];
            int width = stack.isEmpty() ? index : index - stack.peek() - 1;
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }
    }
    
    // Pop remaining bars and calculate area
    while (!stack.isEmpty()) {
        int height = heights[stack.pop()];
        int width = stack.isEmpty() ? index : index - stack.peek() - 1;
        int area = height * width;
        maxArea = Math.max(maxArea, area);
    }
    
    return maxArea;
}
```

### How It Works:
1. Stack stores indices of bars in increasing order
2. For each bar:
   - If higher than top, push (maintains order)
   - If lower, pop top and calculate its rectangle area
   - Width is distance to previous unpopped bar
3. After iteration, pop remaining bars
4. Track maximum area found

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Monotonic Stack | O(n) | O(n) | **Best** - Single pass |
| Divide & Conquer | O(n log n) | O(log n) | Slower |
| Brute Force | O(n²) | O(1) | Very slow |

## Test Cases

```java
// Test 1: Basic case
int[] heights1 = {2, 1, 5, 6, 2, 3};
// Output: 10

// Test 2: Single bar
int[] heights2 = {5};
// Output: 5

// Test 3: All same
int[] heights3 = {2, 2, 2, 2};
// Output: 8

// Test 4: Decreasing
int[] heights4 = {5, 4, 3, 2, 1};
// Output: 6 (height 2, width 3)

// Test 5: Increasing then decreasing
int[] heights5 = {1, 2, 3, 4, 5, 4, 3, 2, 1};
// Output: 15 (height 5, width 3)
```

## Key Takeaways
- ✅ Monotonic stack maintains increasing order
- ✅ O(n) single pass solution
- ✅ Width = distance between bars
- ✅ Calculate area when popping
- ✅ Handle remaining bars after loop
- ✅ Elegant stack-based approach

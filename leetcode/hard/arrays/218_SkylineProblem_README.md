# LeetCode Problem 218: Skyline Problem

## Problem Statement
You are given a set of buildings represented as 2D arrays `[left, right, height]`. Return the skyline formed by these buildings as a list of key points. Each key point is represented as `[x, y]` where x is the x-coordinate and y is the maximum height at that x-coordinate.

## Theory

### What is Skyline Problem?
This problem finds the outline/silhouette of a group of buildings from a distance.

### Key Concepts:
- **Event-based**: Treat building starts and ends as events
- **Height Tracking**: Maintain active heights at each x-coordinate
- **TreeMap**: Efficient max height lookup
- **Key Points**: When max height changes

### Algorithm Strategy:
1. Create events for building starts and ends
2. Sort events by x-coordinate
3. Use TreeMap to track active heights
4. For each event, update heights
5. Add to result when max height changes

## Example

### Input:
```
buildings = [[0, 2, 3], [2, 5, 3]]
```

### Step-by-Step:
```
Buildings:  |--3--|
            |----3----|

Events:
(0, start, 3), (2, start, 3), (2, end, 3), (5, end, 3)

Process:
x=0: Add height 3 → maxHeight=3 → [0, 3]
x=2: Add height 3 (count=2), maxHeight=3 (no change)
x=2: Remove height 3 (count=1), maxHeight=3 (no change)
x=5: Remove height 3 (count=0), maxHeight=0 → [5, 0]

Result: [[0, 3], [5, 0]]
```

### Output:
```
[[0, 3], [5, 0]]
```

## Java Implementation

### TreeMap Heap-based (Optimal - O(n log n) time, O(n) space):
```java
public List<List<Integer>> getSkyline(int[][] buildings) {
    List<List<Integer>> result = new ArrayList<>();
    if (buildings == null || buildings.length == 0) {
        return result;
    }
    
    List<int[]> events = new ArrayList<>();
    
    // Create start and end events
    for (int[] building : buildings) {
        events.add(new int[]{building[0], 0, building[2]}); // start
        events.add(new int[]{building[1], 1, building[2]}); // end
    }
    
    // Sort: x coordinate, then starts before ends
    events.sort((a, b) -> {
        if (a[0] != b[0]) return a[0] - b[0];
        return a[1] - b[1];
    });
    
    TreeMap<Integer, Integer> heightCount = new TreeMap<>((a, b) -> b - a);
    heightCount.put(0, 1);
    
    for (int[] event : events) {
        int x = event[0];
        int type = event[1];
        int height = event[2];
        
        if (type == 0) {
            heightCount.put(height, heightCount.getOrDefault(height, 0) + 1);
        } else {
            heightCount.put(height, heightCount.get(height) - 1);
            if (heightCount.get(height) == 0) {
                heightCount.remove(height);
            }
        }
        
        int maxHeight = heightCount.firstKey();
        
        if (result.isEmpty() || maxHeight != result.get(result.size() - 1).get(1)) {
            result.add(Arrays.asList(x, maxHeight));
        }
    }
    
    return result;
}
```

### How It Works:
1. Split buildings into start/end events
2. Sort by x-coordinate, starts before ends at same x
3. TreeMap maintains heights in descending order
4. For each event, update height count
5. Check if max height changed, add to result if so

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| TreeMap Events | O(n log n) | O(n) | **Best** - Clean solution |
| Multiset | O(n log n) | O(n) | Similar complexity |
| Segment Tree | O(n log n) | O(n) | More complex |

## Test Cases

```java
// Test 1: Non-overlapping buildings
int[][] buildings1 = {{0, 2, 3}, {2, 5, 3}};
// Output: [[0, 3], [5, 0]]

// Test 2: Overlapping buildings
int[][] buildings2 = {{0, 2, 3}, {1, 5, 3}};
// Output: [[0, 3], [5, 0]]

// Test 3: Buildings of different heights
int[][] buildings3 = {{0, 2, 3}, {1, 5, 5}};
// Output: [[0, 3], [1, 5], [5, 0]]

// Test 4: Single building
int[][] buildings4 = {{0, 2, 3}};
// Output: [[0, 3], [2, 0]]

// Test 5: Nested buildings
int[][] buildings5 = {{0, 5, 7}, {1, 3, 4}};
// Output: [[0, 7], [5, 0]]
```

## Key Takeaways
- ✅ Event-based approach is cleaner than sweep line
- ✅ TreeMap provides efficient max height lookup
- ✅ Handle start/end events separately
- ✅ Track height counts for duplicates
- ✅ Only add to result when height changes
- ✅ Sort events carefully (x-coordinate first)

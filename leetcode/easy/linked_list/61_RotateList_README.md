# LeetCode Problem 61: Rotate List

## Problem Statement
Given the head of a linked list, rotate the list to the right by k places.

## Theory

### What is Rotate List?
This problem rotates a linked list by moving the last k elements to the front.

### Key Concepts:
- **Right Rotation**: Move last k to front
- **Circular Connection**: Connect tail to head
- **Modulo k**: Handle k > length
- **In-place**: No extra structures

### Algorithm Strategy:
1. Find length and tail
2. Connect tail to head (circle)
3. Find new head position
4. Cut the circle

## Example

### Input:
```
1 → 2 → 3 → 4 → 5, k=2
```

### Step-by-Step:
```
Step 1: Find tail and length (5)
k = 2 % 5 = 2

Step 2: Connect tail to head
1 → 2 → 3 → 4 → 5 → (back to 1)

Step 3: Find position for new head
position = 5 - 2 - 1 = 2 (after 2 steps from head, we're at 3)

Step 4: Cut before new head
new head = 4

Result: 4 → 5 → 1 → 2 → 3
```

### Output:
```
4 → 5 → 1 → 2 → 3
```

## Java Implementation

### Circle Connect and Cut (Optimal - O(n) time, O(1) space):
```java
public ListNode rotateRight(ListNode head, int k) {
    if (head == null || head.next == null) {
        return head;
    }
    
    int length = 0;
    ListNode curr = head;
    ListNode tail = null;
    
    // Find length and tail
    while (curr != null) {
        length++;
        tail = curr;
        curr = curr.next;
    }
    
    k = k % length;
    
    if (k == 0) {
        return head;
    }
    
    // Connect tail to head (circle)
    tail.next = head;
    
    // Find new tail (length - k steps from head)
    curr = head;
    for (int i = 0; i < length - k - 1; i++) {
        curr = curr.next;
    }
    
    ListNode newHead = curr.next;
    curr.next = null;
    
    return newHead;
}
```

### How It Works:
1. Get length and tail
2. Make circle: tail.next = head
3. Find new tail at position (length - k - 1)
4. New head is curr.next
5. Cut at curr.next = null

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Circle Connect | O(n) | O(1) | **Best** - Elegant |
| Deque | O(n) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Basic rotation
// 1→2→3→4→5, k=2
// Output: 4→5→1→2→3

// Test 2: k equals length
// 1→2→3, k=3
// Output: 1→2→3

// Test 3: k > length
// 1→2→3, k=5 (same as k=2)
// Output: 2→3→1

// Test 4: Single node
// 1, k=1
// Output: 1

// Test 5: k=0
// 1→2→3, k=0
// Output: 1→2→3
```

## Key Takeaways
- ✅ Circle connection technique
- ✅ Modulo handles k > length
- ✅ O(n) time, O(1) space
- ✅ Find new head position carefully
- ✅ Cut to break circle

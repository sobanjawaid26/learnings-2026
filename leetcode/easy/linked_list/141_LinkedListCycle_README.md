# LeetCode Problem 141: Linked List Cycle

## Problem Statement
Given head, the head of a linked list, determine if the linked list has a cycle in it. There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the next pointer.

## Theory

### What is Linked List Cycle?
This problem detects if a linked list contains a cycle using Floyd's algorithm.

### Key Concepts:
- **Floyd's Algorithm**: Slow and fast pointers
- **Tortoise and Hare**: Slow moves 1 step, fast moves 2 steps
- **Meeting Point**: If cycle exists, they will meet
- **O(1) Space**: No extra data structures needed

### Algorithm Strategy:
1. Initialize slow and fast at head
2. Move slow 1 step, fast 2 steps each iteration
3. If they meet, cycle exists
4. If fast reaches null, no cycle

## Example

### Input:
```
3 → 2 → 0 → -4 → (back to 2)
         ↑_________|
```

### Step-by-Step:
```
Initial: slow=3, fast=3

Step 1: slow=2, fast=0
Step 2: slow=0, fast=2
Step 3: slow=-4, fast=0
Step 4: slow=2, fast=-4
Step 5: slow=0, fast=2
Step 6: slow=-4, fast=-4 ✓ (same node)

Result: true
```

### Output:
```
true
```

## Java Implementation

### Floyd's Cycle Detection (Optimal - O(n) time, O(1) space):
```java
public boolean hasCycle(ListNode head) {
    if (head == null || head.next == null) {
        return false;
    }
    
    ListNode slow = head;
    ListNode fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        
        if (slow == fast) {
            return true;
        }
    }
    
    return false;
}
```

### How It Works:
1. Start both at head
2. Slow moves 1 step, fast 2 steps
3. If cycle, fast catches up with slow
4. If no cycle, fast reaches null

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Floyd's | O(n) | O(1) | **Best** - In-place |
| HashSet | O(n) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Cycle exists
// 3→2→0→-4→(to 2)
// Output: true

// Test 2: No cycle
// 1→2
// Output: false

// Test 3: Single node
// 1
// Output: false

// Test 4: Self cycle
// 1→(to 1)
// Output: true

// Test 5: Two nodes cycle
// 1→2→(to 1)
// Output: true
```

## Key Takeaways
- ✅ Floyd's algorithm is elegant and efficient
- ✅ O(1) space without extra structures
- ✅ Slow moves 1, fast moves 2 steps
- ✅ Meeting point indicates cycle
- ✅ Works for any cycle position

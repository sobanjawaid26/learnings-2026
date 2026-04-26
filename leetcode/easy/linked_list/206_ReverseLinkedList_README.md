# LeetCode Problem 206: Reverse Linked List

## Problem Statement
Given the head of a singly linked list, reverse the list and return the reversed list.

## Theory

### What is Reverse Linked List?
This problem reverses the direction of all pointers in a linked list so the tail becomes the head.

### Key Concepts:
- **Pointer Reversal**: Change link direction from node to previous
- **Three Pointers**: Track previous, current, and next
- **In-place Modification**: No extra space for new list
- **Iterative vs Recursive**: Both valid approaches

### Algorithm Strategy:
1. Initialize prev = null, curr = head
2. While curr not null:
   - Save curr.next
   - Point curr.next to prev
   - Move prev and curr forward
3. Return prev as new head

## Example

### Input:
```
1 → 2 → 3 → 4 → null
```

### Step-by-Step:
```
Initial: prev=null, curr=1

Step 1:
nextTemp=2, 1→null, prev=1, curr=2
null ← 1   2 → 3 → 4 → null

Step 2:
nextTemp=3, 2→1, prev=2, curr=3
null ← 1 ← 2   3 → 4 → null

Step 3:
nextTemp=4, 3→2, prev=3, curr=4
null ← 1 ← 2 ← 3   4 → null

Step 4:
nextTemp=null, 4→3, prev=4, curr=null
null ← 1 ← 2 ← 3 ← 4

Return prev (4)
```

### Output:
```
4 → 3 → 2 → 1 → null
```

## Java Implementation

### Iterative Approach (Optimal - O(n) time, O(1) space):
```java
public ListNode reverseList(ListNode head) {
    ListNode prev = null;
    ListNode curr = head;
    
    while (curr != null) {
        // Store next node
        ListNode nextTemp = curr.next;
        // Reverse the link
        curr.next = prev;
        // Move prev and curr one step forward
        prev = curr;
        curr = nextTemp;
    }
    
    return prev;
}
```

### How It Works:
1. Initialize prev = null (no previous node)
2. For each node:
   - Save the next node
   - Point current to previous
   - Move forward
3. Return prev as new head

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Iterative | O(n) | O(1) | **Best** - In-place |
| Recursive | O(n) | O(n) | Stack space |

## Test Cases

```java
// Test 1: Normal list
// Input: 1→2→3→4→null
// Output: 4→3→2→1→null

// Test 2: Single node
// Input: 1→null
// Output: 1→null

// Test 3: Two nodes
// Input: 1→2→null
// Output: 2→1→null

// Test 4: Empty list
// Input: null
// Output: null

// Test 5: Large list
// Input: 1→2→3→...→100→null
// Output: 100→99→98→...→1→null
```

## Key Takeaways
- ✅ Three pointers: prev, curr, next
- ✅ In-place reversal with O(1) space
- ✅ O(n) time to visit all nodes
- ✅ Iterative preferred for space efficiency
- ✅ Handle edge cases (empty, single node)

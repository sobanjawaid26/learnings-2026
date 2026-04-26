# LeetCode Problem 92: Reverse Linked List II

## Problem Statement
Given the head of a singly linked list and two integers left and right where left <= right, reverse the nodes of the list from position left to position right, and return the reversed list.

## Theory

### What is Reverse Linked List II?
This problem reverses only a portion of the linked list between two positions.

### Key Concepts:
- **Partial Reversal**: Reverse only from left to right
- **Pointer Manipulation**: Careful rewiring
- **Dummy Node**: Handles edge cases
- **In-place**: No extra data structures

### Algorithm Strategy:
1. Find node before left position
2. Reverse nodes from left to right
3. Connect reversed section back

## Example

### Input:
```
1 → 2 → 3 → 4 → 5 → null, left=2, right=4
```

### Step-by-Step:
```
dummy → 1 → 2 → 3 → 4 → 5

prev at 1 (position before left)
curr at 2 (left position)

Reverse 2-4:
Move 3 before 2: dummy → 1 → 3 → 2 → 4 → 5
Move 4 before 2: dummy → 1 → 4 → 3 → 2 → 5

Result: 1 → 4 → 3 → 2 → 5 → null
```

### Output:
```
1 → 4 → 3 → 2 → 5 → null
```

## Java Implementation

### Iterative Reversal (Optimal - O(n) time, O(1) space):
```java
public ListNode reverseBetween(ListNode head, int left, int right) {
    if (head == null || left == right) {
        return head;
    }
    
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode prev = dummy;
    
    for (int i = 0; i < left - 1; i++) {
        prev = prev.next;
    }
    
    ListNode curr = prev.next;
    
    for (int i = 0; i < right - left; i++) {
        ListNode nextNode = curr.next;
        curr.next = nextNode.next;
        nextNode.next = prev.next;
        prev.next = nextNode;
    }
    
    return dummy.next;
}
```

### How It Works:
1. Find node before left position
2. For each position to reverse:
   - Move next node to before current
   - This builds reversed section
3. Connection happens automatically

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Iterative | O(n) | O(1) | **Best** - In-place |
| Recursive | O(n) | O(n) | Stack space |

## Test Cases

```java
// Test 1: Reverse middle
// 1→2→3→4→5, left=2, right=4
// Output: 1→4→3→2→5

// Test 2: Reverse from start
// 1→2→3→4→5, left=1, right=3
// Output: 3→2→1→4→5

// Test 3: Reverse single
// 1→2→3, left=2, right=2
// Output: 1→2→3

// Test 4: Reverse all
// 1→2→3, left=1, right=3
// Output: 3→2→1

// Test 5: Two nodes
// 1→2, left=1, right=2
// Output: 2→1
```

## Key Takeaways
- ✅ Dummy node for edge cases
- ✅ Find left position node
- ✅ Move nodes before current
- ✅ O(n) time, O(1) space
- ✅ Elegant pointer manipulation

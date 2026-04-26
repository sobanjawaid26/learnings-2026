# LeetCode Problem 19: Remove Nth Node From End of List

## Problem Statement
Given the head of a linked list, remove the nth node from the end of the list and return the head of the list.

## Theory

### What is Remove Nth Node From End?
This problem removes a node at position n from the end.

### Key Concepts:
- **Nth from End**: Position relative to tail
- **Two Pointers**: Maintain distance
- **Dummy Node**: Handles head removal
- **In-place**: No extra structures

### Algorithm Strategy:
1. Create two pointers with n+1 gap
2. Move both until first reaches null
3. Remove node by skipping

## Example

### Input:
```
1 → 2 → 3 → 4 → 5, n=2
```

### Step-by-Step:
```
dummy → 1 → 2 → 3 → 4 → 5

Create n+1 (3) gap between first and second
first reaches 5, second at 3

Skip node 4: 3.next = 5

Result: 1 → 2 → 3 → 5
```

### Output:
```
1 → 2 → 3 → 5
```

## Java Implementation

### Two Pointer (Optimal - O(n) time, O(1) space):
```java
public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    
    ListNode first = dummy;
    ListNode second = dummy;
    
    for (int i = 0; i <= n; i++) {
        first = first.next;
    }
    
    while (first != null) {
        first = first.next;
        second = second.next;
    }
    
    second.next = second.next.next;
    
    return dummy.next;
}
```

### How It Works:
1. Create n+1 distance gap
2. Move both pointers to end
3. Remove node by skipping

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(n) | O(1) | **Best** - Single pass |
| Length Calc | O(n) | O(1) | Two passes |

## Test Cases

```java
// Test 1: Remove middle
// 1→2→3→4→5, n=2
// Output: 1→2→3→5

// Test 2: Remove head
// 1→2, n=2
// Output: 2

// Test 3: Remove tail
// 1→2→3, n=1
// Output: 1→2

// Test 4: Single node
// 1, n=1
// Output: null

// Test 5: Two nodes
// 1→2, n=1
// Output: 1
```

## Key Takeaways
- ✅ Two pointer gap technique
- ✅ Dummy node for edge cases
- ✅ O(n) time, O(1) space
- ✅ Single pass solution
- ✅ Handles all positions

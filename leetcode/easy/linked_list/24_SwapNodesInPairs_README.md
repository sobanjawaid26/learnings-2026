# LeetCode Problem 24: Swap Nodes in Pairs

## Problem Statement
Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)

## Theory

### What is Swap Nodes in Pairs?
This problem swaps adjacent node pairs in a linked list.

### Key Concepts:
- **Pair Swapping**: Swap nodes 1&2, 3&4, etc.
- **Pointer Manipulation**: Rewire connections
- **Dummy Node**: Simplifies head swap
- **In-place**: No extra data structures

### Algorithm Strategy:
1. Create dummy node
2. For each pair:
   - Swap their connections
   - Move to next pair
3. Continue until less than 2 nodes remain

## Example

### Input:
```
1 → 2 → 3 → 4 → null
```

### Step-by-Step:
```
dummy → 1 → 2 → 3 → 4 → null

Swap 1 and 2:
dummy → 2 → 1 → 3 → 4

prev=1, next iteration

Swap 3 and 4:
dummy → 2 → 1 → 4 → 3

Result: 2 → 1 → 4 → 3 → null
```

### Output:
```
2 → 1 → 4 → 3 → null
```

## Java Implementation

### Iterative Swap (Optimal - O(n) time, O(1) space):
```java
public ListNode swapPairs(ListNode head) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode prev = dummy;
    
    while (prev.next != null && prev.next.next != null) {
        ListNode first = prev.next;
        ListNode second = prev.next.next;
        
        prev.next = second;
        first.next = second.next;
        second.next = first;
        
        prev = first;
    }
    
    return dummy.next;
}
```

### How It Works:
1. Use dummy for head handling
2. For each pair (first, second):
   - Connect prev to second
   - Connect first to second.next
   - Connect second to first
3. Move prev to first for next pair

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Iterative | O(n) | O(1) | **Best** - In-place |
| Recursive | O(n) | O(n) | Stack space |

## Test Cases

```java
// Test 1: Even length
// 1→2→3→4
// Output: 2→1→4→3

// Test 2: Odd length
// 1→2→3
// Output: 2→1→3

// Test 3: Single node
// 1
// Output: 1

// Test 4: Two nodes
// 1→2
// Output: 2→1

// Test 5: Already swapped
// 2→1→4→3
// Output: 1→2→3→4
```

## Key Takeaways
- ✅ Dummy node simplifies head swap
- ✅ Careful pointer manipulation
- ✅ O(n) time, O(1) space
- ✅ Handles odd and even lengths
- ✅ In-place solution

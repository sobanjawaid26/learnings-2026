# LeetCode Problem 83: Remove Duplicates from Sorted List

## Problem Statement
Given the head of a sorted linked list, delete all duplicates such that each element appears only once. Return the linked list sorted as well.

## Theory

### What is Remove Duplicates from Sorted List?
This problem removes duplicate nodes from a sorted linked list.

### Key Concepts:
- **Sorted Property**: Duplicates are consecutive
- **Single Pass**: Check current and next
- **Skip Duplicates**: Point to next non-duplicate
- **In-place**: Modify list directly

### Algorithm Strategy:
1. Start at head
2. While current and next exist:
   - If equal, skip next
   - Otherwise move forward

## Example

### Input:
```
1 → 1 → 2 → 3 → 3 → null
```

### Step-by-Step:
```
curr at 1, next at 1 (duplicate)
Skip: curr.next → 2
curr at 1 → 2 → 3 → 3

curr at 2, next at 3 (different)
Move: curr → 3

curr at 3, next at 3 (duplicate)
Skip: curr.next → null

curr at 3, next is null
Exit

Result: 1 → 2 → 3
```

### Output:
```
1 → 2 → 3 → null
```

## Java Implementation

### Single Pass (Optimal - O(n) time, O(1) space):
```java
public ListNode deleteDuplicates(ListNode head) {
    ListNode curr = head;
    
    while (curr != null && curr.next != null) {
        if (curr.val == curr.next.val) {
            curr.next = curr.next.next;
        } else {
            curr = curr.next;
        }
    }
    
    return head;
}
```

### How It Works:
1. Start at head
2. While current and next exist:
   - If values equal, skip next
   - Otherwise move forward
3. Return modified head

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Single Pass | O(n) | O(1) | **Best** - Optimal |
| Two Pointer | O(n) | O(1) | Similar |

## Test Cases

```java
// Test 1: Multiple duplicates
// 1→1→2→3→3
// Output: 1→2→3

// Test 2: All same
// 1→1→1→1
// Output: 1

// Test 3: No duplicates
// 1→2→3
// Output: 1→2→3

// Test 4: Single node
// 1
// Output: 1

// Test 5: Consecutive duplicates
// 1→1→1→2→2→3
// Output: 1→2→3
```

## Key Takeaways
- ✅ Single pass solution
- ✅ O(1) space in-place
- ✅ Check current vs next
- ✅ Skip by pointing to next.next
- ✅ Works only for sorted lists

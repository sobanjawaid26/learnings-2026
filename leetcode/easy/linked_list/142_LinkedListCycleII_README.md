# LeetCode Problem 142: Linked List Cycle II

## Problem Statement
Given the head of a linked list, return the node where the cycle begins. If there is no cycle, return null.

## Theory

### What is Linked List Cycle II?
This problem finds where a cycle starts in a linked list.

### Key Concepts:
- **Floyd's Algorithm**: Two phases
- **Phase 1**: Detect if cycle exists
- **Phase 2**: Find cycle start
- **Mathematical Property**: Distances work out perfectly

### Algorithm Strategy:
1. Use slow/fast pointers to detect cycle
2. When they meet, move one to head
3. Move both at same speed
4. They meet at cycle start

## Example

### Input:
```
3 → 2 → 0 → -4 → (back to 2)
         ↑ cycle start
```

### Step-by-Step:
```
Phase 1 - Detect:
slow and fast eventually meet at some node

Phase 2 - Find start:
ptr1 at head (3), ptr2 at meeting point
Move both 1 step at a time
They meet at cycle start (2)
```

### Output:
```
2 (the start of the cycle)
```

## Java Implementation

### Floyd's Two-Phase (Optimal - O(n) time, O(1) space):
```java
public ListNode detectCycle(ListNode head) {
    if (head == null || head.next == null) {
        return null;
    }
    
    ListNode slow = head;
    ListNode fast = head;
    
    // Phase 1: Detect cycle
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        
        if (slow == fast) {
            // Phase 2: Find cycle start
            ListNode ptr1 = head;
            ListNode ptr2 = slow;
            
            while (ptr1 != ptr2) {
                ptr1 = ptr1.next;
                ptr2 = ptr2.next;
            }
            
            return ptr1;
        }
    }
    
    return null;
}
```

### How It Works:
1. Phase 1: Detect cycle with slow/fast
2. Phase 2: Start ptr1 at head, ptr2 at meeting
3. Move both 1 step at a time
4. They meet at cycle start

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Floyd's | O(n) | O(1) | **Best** - Mathematical |
| HashSet | O(n) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Cycle at index 1
// 3→2→0→-4→(to 2)
// Output: 2

// Test 2: Cycle at head
// 1→2→(to 1)
// Output: 1

// Test 3: No cycle
// 1→2→3
// Output: null

// Test 4: Single node cycle
// 1→(to 1)
// Output: 1

// Test 5: Cycle at end
// 1→2→3→4→(to 3)
// Output: 3
```

## Key Takeaways
- ✅ Floyd's algorithm elegant and efficient
- ✅ Two-phase approach
- ✅ O(n) time, O(1) space
- ✅ Mathematical property ensures meeting
- ✅ Works for any cycle position

# LeetCode Problem 160: Intersection of Two Linked Lists

## Problem Statement
Given the heads of two singly linked-lists headA and headB, return the node at which the two lists intersect. If the two linked lists have no intersection at all, return null.

## Theory

### What is Intersection of Two Linked Lists?
This problem finds the node where two linked lists converge.

### Key Concepts:
- **Two Pointers**: Start from both heads
- **Length Balancing**: Traverse both at same pace
- **Intersection Point**: Same node object, not same value
- **O(1) Space**: No extra structures

### Algorithm Strategy:
1. Start pointers at both heads
2. Move both forward
3. When one reaches end, redirect to other's head
4. They'll meet at intersection (or both reach null)

## Example

### Input:
```
ListA: 4 → 1 → 8 → 4 → 5 → null
ListB: 5 → 6 → 1 → 8 → 4 → 5 → null
              ↑ intersection
```

### Step-by-Step:
```
a at 4, b at 5
a→1, b→6
a→8, b→1
a→4, b→8
a→5, b→4
a→null, b→5 → (redirect a to headB)
b→null, a→4 → (redirect b to headA)

Continue until they meet at 8
```

### Output:
```
8 (the intersection node)
```

## Java Implementation

### Two Pointer (Optimal - O(m+n) time, O(1) space):
```java
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
    if (headA == null || headB == null) {
        return null;
    }
    
    ListNode a = headA;
    ListNode b = headB;
    
    while (a != b) {
        a = a == null ? headB : a.next;
        b = b == null ? headA : b.next;
    }
    
    return a;
}
```

### How It Works:
1. Start a at headA, b at headB
2. Move both forward
3. When a reaches end, switch to headB
4. When b reaches end, switch to headA
5. They meet at intersection or null

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(m+n) | O(1) | **Best** - Elegant |
| HashSet | O(m+n) | O(m) | Uses extra space |

## Test Cases

```java
// Test 1: Intersection exists
// A: 4→1→8→4→5, B: 5→6→1→8→4→5
// Output: 8

// Test 2: No intersection
// A: 1→2, B: 3→4
// Output: null

// Test 3: One empty
// A: null, B: 1→2
// Output: null

// Test 4: Same list
// A: 1→2→3, B: 1→2→3
// Output: 1

// Test 5: Intersection at end
// A: 1→2→3→5, B: 4→5
// Output: 5
```

## Key Takeaways
- ✅ Two pointer technique balances lengths
- ✅ O(m+n) time without extra space
- ✅ No need to calculate lengths
- ✅ Elegant and intuitive solution
- ✅ Works for different length lists

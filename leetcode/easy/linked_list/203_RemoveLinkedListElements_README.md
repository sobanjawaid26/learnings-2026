# LeetCode Problem 203: Remove Linked List Elements

## Problem Statement
Given the head of a linked list and an integer val, remove all the nodes of the linked list that have `Node.val == val`, and return the new head.

## Theory

### What is Remove Linked List Elements?
This problem removes all nodes with a specific value while maintaining list integrity.

### Key Concepts:
- **Dummy Node**: Simplifies head removal
- **Single Pass**: Traverse once and remove
- **Skip Node**: Point previous to next when found
- **Handle Head**: Dummy handles edge case

### Algorithm Strategy:
1. Create dummy node pointing to head
2. Traverse with current pointer
3. If next node matches val, skip it
4. Otherwise move to next
5. Return dummy.next

## Example

### Input:
```
1 → 2 → 6 → 3 → 4 → 5 → 6 → null
val = 6
```

### Step-by-Step:
```
dummy → 1 → 2 → 6 → 3 → 4 → 5 → 6 → null
curr at dummy

curr.next=1, 1≠6, curr→1
curr.next=2, 2≠6, curr→2
curr.next=6, 6==6, skip: curr.next=curr.next.next (→3)
curr.next=3, 3≠6, curr→3
curr.next=4, 4≠6, curr→4
curr.next=5, 5≠6, curr→5
curr.next=6, 6==6, skip: curr.next=null
curr.next=null, exit

Result: 1 → 2 → 3 → 4 → 5 → null
```

### Output:
```
1 → 2 → 3 → 4 → 5 → null
```

## Java Implementation

### Dummy Node Approach (Optimal - O(n) time, O(1) space):
```java
public ListNode removeElements(ListNode head, int val) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode curr = dummy;
    
    while (curr.next != null) {
        if (curr.next.val == val) {
            curr.next = curr.next.next;
        } else {
            curr = curr.next;
        }
    }
    
    return dummy.next;
}
```

### How It Works:
1. Create dummy pointing to head
2. Traverse list with curr
3. When next node matches val, skip it
4. Otherwise move forward
5. Return dummy.next as new head

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Dummy Node | O(n) | O(1) | **Best** - Single pass |
| Recursive | O(n) | O(n) | Stack space |

## Test Cases

```java
// Test 1: Multiple values
// 1→2→6→3→4→5→6, remove 6
// Output: 1→2→3→4→5

// Test 2: Remove head
// 6→2→3, remove 6
// Output: 2→3

// Test 3: All same
// 1→1→1, remove 1
// Output: null

// Test 4: None match
// 1→2→3, remove 6
// Output: 1→2→3

// Test 5: Consecutive
// 1→6→6→3, remove 6
// Output: 1→3
```

## Key Takeaways
- ✅ Dummy node simplifies head removal
- ✅ Single pass through list
- ✅ Skip by pointing to next.next
- ✅ O(1) space solution
- ✅ Clean and readable approach

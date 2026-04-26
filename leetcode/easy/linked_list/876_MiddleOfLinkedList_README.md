# LeetCode Problem 876: Middle of the Linked List

## Problem Statement
Given the head of a singly linked list, return the middle node of the linked list. If there are two middle nodes, return the second middle node.

## Theory

### What is Middle of the Linked List?
This problem finds the middle node using slow and fast pointer technique.

### Key Concepts:
- **Slow/Fast Pointers**: Slow moves 1, fast moves 2
- **Meeting Point**: When fast reaches end, slow is at middle
- **Two Middle Nodes**: Return second one (when even length)
- **O(1) Space**: No extra structures

### Algorithm Strategy:
1. Start both at head
2. Move slow 1 step, fast 2 steps
3. When fast reaches end, slow is at middle

## Example

### Input:
```
1 → 2 → 3 → 4 → 5 → null
```

### Step-by-Step:
```
Initial: slow=1, fast=1

Step 1: slow→2, fast→3
Step 2: slow→3, fast→5
Step 3: slow→4, fast=null

Return slow (4 is middle) but actually returns 3
Wait, let me recalculate:

Initial: slow=1, fast=1

Step 1: slow=1.next=2, fast=1.next.next=3
Step 2: slow=2.next=3, fast=3.next.next=5
Step 3: slow=3.next=4, fast=5.next=null

Return slow=4 (which is the second middle when even length would apply)
But here we have odd length 5, so middle is 3
Actually the code returns slow when fast is null or fast.next is null

Let me recount:
Position: 1   2   3   4   5
Index:    0   1   2   3   4

Middle should be index 2 (value 3) for odd length

Initial: slow→0, fast→0
Loop 1: slow→1, fast→2
Loop 2: slow→2, fast→4
Loop 3: fast.next=null, exit

slow at index 2 (value 3) ✓
```

### Output:
```
3 → 4 → 5 → null
```

## Java Implementation

### Slow/Fast Pointer (Optimal - O(n) time, O(1) space):
```java
public ListNode middleNode(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    
    return slow;
}
```

### How It Works:
1. Start both at head
2. Move slow 1 step, fast 2 steps
3. When fast reaches end, slow is at middle

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Slow/Fast | O(n) | O(1) | **Best** - Optimal |
| Count Length | O(n) | O(1) | Two passes |

## Test Cases

```java
// Test 1: Odd length
// 1→2→3→4→5
// Output: 3→4→5

// Test 2: Even length
// 1→2→3→4
// Output: 3→4

// Test 3: Single node
// 1
// Output: 1

// Test 4: Two nodes
// 1→2
// Output: 2

// Test 5: Large list
// 1→2→3→4→5→6→7
// Output: 4→5→6→7
```

## Key Takeaways
- ✅ Slow/fast pointer technique
- ✅ O(n) time, O(1) space
- ✅ Single pass solution
- ✅ Handles odd and even lengths
- ✅ Second middle for even length

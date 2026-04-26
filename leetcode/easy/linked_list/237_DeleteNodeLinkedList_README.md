# LeetCode Problem 237: Delete Node in a Linked List

## Problem Statement
There is a singly-linked list head and we want to delete a node node in it. You are given the node to be deleted node. You will not be given access to the first node of head. All the values of the linked list are unique, and it is guaranteed that the node to be deleted is not the last node in the linked list.

## Theory

### What is Delete Node in a Linked List?
This problem tricks you into deleting a node without access to its previous node.

### Key Concepts:
- **Copy Approach**: Copy next node's value to current
- **Skip Next**: Point to node after next
- **No Previous Access**: Can't use traditional deletion
- **O(1) Time**: Direct operation on given node

### Algorithm Strategy:
1. Copy value from next node to current
2. Skip the next node by pointing to next.next
3. Node is effectively deleted

## Example

### Input:
```
4 → 5 → 1 → 9 → null
     ↑ (delete this)
```

### Step-by-Step:
```
Original: 4 → 5 → 1 → 9 → null

Copy next value:
node.val = 5 becomes 1
4 → 1 → 1 → 9 → null
     ↑

Skip next:
node.next = node.next.next
4 → 1 → 9 → null
     ↑

Result: 4 → 1 → 9 → null (5 is deleted)
```

### Output:
```
4 → 1 → 9 → null
```

## Java Implementation

### Copy Value (O(1) time, O(1) space):
```java
public void deleteNode(ListNode node) {
    // Copy next node's value to current
    node.val = node.next.val;
    // Skip next node
    node.next = node.next.next;
}
```

### How It Works:
1. Copy value from node.next to node
2. Point node.next to node.next.next
3. This effectively removes the next node

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Copy Value | O(1) | O(1) | **Best** - Constant time |
| Traditional | N/A | N/A | Can't use without previous |

## Test Cases

```java
// Test 1: Delete middle node
// 4→5→1→9, delete 5
// Output: 4→1→9

// Test 2: Delete from larger list
// 1→2→3→4→5, delete 3
// Output: 1→2→4→5

// Test 3: Delete second node
// 1→2→3, delete 2
// Output: 1→3

// Test 4: Single value copy
// 1→2, delete 1
// Output: 1→(was 2)

// Test 5: Delete repeated values
// 1→1→1→1, delete second 1
// Output: 1→1→1
```

## Key Takeaways
- ✅ Copy approach solves impossible problem
- ✅ O(1) time without traversal
- ✅ Clever use of node structure
- ✅ Effectively hides original node
- ✅ Limitation: Can't delete last node

# LeetCode Problem 21: Merge Two Sorted Lists

## Problem Statement
You are given the heads of two sorted linked lists list1 and list2. Merge the two lists in a one sorted list. The list should be made by splicing together the nodes of the two lists. Return the head of the merged linked list.

## Theory

### What is Merge Two Sorted Lists?
This problem merges two sorted linked lists into one sorted list.

### Key Concepts:
- **Two Pointers**: Compare nodes from both lists
- **Append Smaller**: Add smaller node to result
- **Link Remaining**: Attach leftover list
- **Dummy Node**: Simplifies initialization

### Algorithm Strategy:
1. Create dummy node
2. Compare nodes from both lists
3. Append smaller node to result
4. Move its pointer forward
5. Attach remaining list

## Example

### Input:
```
list1: 1 → 2 → 4 → null
list2: 1 → 3 → 4 → null
```

### Step-by-Step:
```
dummy → ?

Compare 1,1: append 1 from list1
dummy → 1 → 2 → 4

Compare 2,1: append 1 from list2
dummy → 1 → 1 → 3 → 4

Compare 2,3: append 2 from list1
dummy → 1 → 1 → 2 → 3 → 4

Compare 4,3: append 3 from list2
dummy → 1 → 1 → 2 → 3 → 4

list1 exhausted, append list2 (4)
dummy → 1 → 1 → 2 → 3 → 4 → 4

Result: 1 → 1 → 2 → 3 → 4 → 4
```

### Output:
```
1 → 1 → 2 → 3 → 4 → 4
```

## Java Implementation

### Two Pointer Merge (Optimal - O(m+n) time, O(1) space):
```java
public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    
    while (list1 != null && list2 != null) {
        if (list1.val <= list2.val) {
            curr.next = list1;
            list1 = list1.next;
        } else {
            curr.next = list2;
            list2 = list2.next;
        }
        curr = curr.next;
    }
    
    curr.next = list1 != null ? list1 : list2;
    
    return dummy.next;
}
```

### How It Works:
1. Create dummy node
2. Compare nodes from both lists
3. Append smaller node
4. Move forward in that list
5. Attach remaining list

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Two Pointer | O(m+n) | O(1) | **Best** - Optimal |
| Recursive | O(m+n) | O(m+n) | Stack space |

## Test Cases

```java
// Test 1: Basic merge
// 1→2→4, 1→3→4
// Output: 1→1→2→3→4→4

// Test 2: Empty list
// null, 1→2
// Output: 1→2

// Test 3: Different lengths
// 1→2→3→4→5, 1→3
// Output: 1→1→2→3→3→4→5

// Test 4: All smaller
// 1→2, 3→4
// Output: 1→2→3→4

// Test 5: Interleaved
// 1→3→5, 2→4→6
// Output: 1→2→3→4→5→6
```

## Key Takeaways
- ✅ Two pointer merge technique
- ✅ O(m+n) time optimal
- ✅ O(1) space solution
- ✅ Dummy node simplifies logic
- ✅ Handle both lists exhaustion

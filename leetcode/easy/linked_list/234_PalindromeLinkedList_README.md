# LeetCode Problem 234: Palindrome Linked List

## Problem Statement
Given the head of a singly linked list, return true if it is a palindrome or false otherwise.

## Theory

### What is Palindrome Linked List?
This problem checks if a linked list reads the same forwards and backwards.

### Key Concepts:
- **Slow/Fast Pointers**: Find middle of list
- **Reverse Second Half**: Minimize space usage
- **Two Pointer Comparison**: Check equality
- **O(1) Space**: No extra data structures

### Algorithm Strategy:
1. Find middle using slow and fast pointers
2. Reverse the second half
3. Compare first half with reversed second half

## Example

### Input:
```
1 → 2 → 2 → 1 → null
```

### Step-by-Step:
```
Step 1: Find middle
slow pointer: 1 → 2 (middle)
fast pointer: 1 → 2 → 1 → null (end)

Step 2: Reverse second half starting at 2
Original: 2 → 1 → null
Reversed: 1 → 2 → null

Step 3: Compare
first: 1 → 2
second: 1 → 2
1==1 ✓, 2==2 ✓

Result: true
```

### Output:
```
true
```

## Java Implementation

### Slow/Fast Pointer + Reverse (Optimal - O(n) time, O(1) space):
```java
public boolean isPalindrome(ListNode head) {
    if (head == null || head.next == null) {
        return true;
    }
    
    // Find middle using slow/fast pointer
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    
    // Reverse second half
    ListNode secondHalf = reverseList(slow);
    
    // Compare first half and reversed second half
    ListNode first = head, second = secondHalf;
    while (second != null) {
        if (first.val != second.val) {
            return false;
        }
        first = first.next;
        second = second.next;
    }
    
    return true;
}

private ListNode reverseList(ListNode head) {
    ListNode prev = null, curr = head;
    while (curr != null) {
        ListNode nextTemp = curr.next;
        curr.next = prev;
        prev = curr;
        curr = nextTemp;
    }
    return prev;
}
```

### How It Works:
1. Use slow/fast pointers to find middle
2. Reverse second half of list
3. Compare values of first and second half
4. Return true if all match

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Slow/Fast Reverse | O(n) | O(1) | **Best** - Optimal |
| Stack | O(n) | O(n) | Uses extra space |

## Test Cases

```java
// Test 1: Palindrome
// Input: 1→2→2→1
// Output: true

// Test 2: Not palindrome
// Input: 1→2→3
// Output: false

// Test 3: Single node
// Input: 1
// Output: true

// Test 4: Two same nodes
// Input: 1→1
// Output: true

// Test 5: Odd length
// Input: 1→2→3→2→1
// Output: true
```

## Key Takeaways
- ✅ Slow/fast pointers find middle efficiently
- ✅ Reverse second half for comparison
- ✅ O(1) space without extra structures
- ✅ Handles odd and even length lists
- ✅ Clean two-pass solution

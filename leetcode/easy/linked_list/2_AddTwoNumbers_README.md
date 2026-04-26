# LeetCode Problem 2: Add Two Numbers

## Problem Statement
You are given two non-empty linked lists representing two non-negative integers. The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list. You may assume the two numbers do not contain any leading zero, except the number 0 itself.

## Theory

### What is Add Two Numbers?
This problem adds two numbers represented as linked lists in reverse order.

### Key Concepts:
- **Reverse Order Digits**: rightmost digit is first
- **Carry Handling**: Track carry from addition
- **Unequal Lengths**: Handle different length lists
- **Final Carry**: May need extra node

### Algorithm Strategy:
1. Traverse both lists simultaneously
2. Add digits plus carry
3. Calculate new digit and carry
4. Create new node with digit
5. Handle remaining nodes and carry

## Example

### Input:
```
l1: 2 → 4 → 3 (represents 342)
l2: 5 → 6 → 4 (represents 465)
```

### Step-by-Step:
```
Step 1: 2+5=7, digit=7, carry=0
Result: 7 → null

Step 2: 4+6=10, digit=0, carry=1
Result: 7 → 0 → null

Step 3: 3+4+1=8, digit=8, carry=0
Result: 7 → 0 → 8 → null

Result represents: 807 (342 + 465 = 807)
```

### Output:
```
7 → 0 → 8 → null
```

## Java Implementation

### Iterative Addition (Optimal - O(max(m,n)) time, O(max(m,n)) space):
```java
public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;
    int carry = 0;
    
    while (l1 != null || l2 != null || carry != 0) {
        int sum = carry;
        
        if (l1 != null) {
            sum += l1.val;
            l1 = l1.next;
        }
        
        if (l2 != null) {
            sum += l2.val;
            l2 = l2.next;
        }
        
        carry = sum / 10;
        curr.next = new ListNode(sum % 10);
        curr = curr.next;
    }
    
    return dummy.next;
}
```

### How It Works:
1. Create dummy node
2. While either list has nodes or carry:
   - Sum = carry + l1.val + l2.val
   - New carry = sum / 10
   - New digit = sum % 10
   - Create new node with digit
3. Return dummy.next

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Iterative | O(max(m,n)) | O(max(m,n)) | **Best** - Clean solution |
| Recursive | O(max(m,n)) | O(max(m,n)) | Stack space |

## Test Cases

```java
// Test 1: Equal length
// 342 + 465 = 807
// [2,4,3] + [5,6,4] = [7,0,8]

// Test 2: Different lengths
// 9999999 + 9999 = 10009998
// [9,9,9,9,9,9,9] + [9,9,9,9]

// Test 3: Simple sum
// 2 + 3 = 5
// [2] + [3] = [5]

// Test 4: With final carry
// 999 + 1 = 1000
// [9,9,9] + [1] = [0,0,0,1]

// Test 5: Zero handling
// 0 + 123 = 123
// [0] + [3,2,1] = [3,2,1]
```

## Key Takeaways
- ✅ Reverse order simplifies digit-by-digit addition
- ✅ Carry propagation is key
- ✅ Handle unequal length lists
- ✅ Don't forget final carry
- ✅ O(max(m,n)) is optimal

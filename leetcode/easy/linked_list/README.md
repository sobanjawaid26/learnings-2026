# LeetCode Easy Linked List Problems

Complete collection of top 15 easy linked list problems from LeetCode with comprehensive Java implementations and detailed educational documentation.

## 📚 Problem Index

### Fundamental Techniques
| # | Problem | Difficulty | Technique | Time | Space |
|---|---------|-----------|-----------|------|-------|
| 1 | [206 - Reverse Linked List](206_ReverseLinkedList_README.md) | Easy | Iteration/Recursion | O(n) | O(1)/O(n) |
| 2 | [234 - Palindrome Linked List](234_PalindromeLinkedList_README.md) | Easy | Slow/Fast Pointer | O(n) | O(1) |
| 3 | [141 - Linked List Cycle](141_LinkedListCycle_README.md) | Easy | Floyd's Algorithm | O(n) | O(1) |
| 4 | [237 - Delete Node in List](237_DeleteNodeLinkedList_README.md) | Easy | Value Copy | O(1) | O(1) |

### Node Manipulation
| # | Problem | Difficulty | Technique | Time | Space |
|---|---------|-----------|-----------|------|-------|
| 5 | [203 - Remove Linked List Elements](203_RemoveLinkedListElements_README.md) | Easy | Dummy Node | O(n) | O(1) |
| 6 | [160 - Intersection of Two Lists](160_IntersectionTwoLinkedLists_README.md) | Easy | Two Pointers | O(m+n) | O(1) |
| 7 | [21 - Merge Two Sorted Lists](21_MergeTwoSortedLists_README.md) | Easy | Two Pointers | O(m+n) | O(1) |
| 8 | [83 - Remove Duplicates from Sorted](83_RemoveDuplicatesSortedList_README.md) | Easy | In-place | O(n) | O(1) |

### Advanced Pointer Techniques
| # | Problem | Difficulty | Technique | Time | Space |
|---|---------|-----------|-----------|------|-------|
| 9 | [2 - Add Two Numbers](2_AddTwoNumbers_README.md) | Easy | Carry Propagation | O(max(m,n)) | O(max(m,n)) |
| 10 | [876 - Middle of Linked List](876_MiddleOfLinkedList_README.md) | Easy | Slow/Fast | O(n) | O(1) |
| 11 | [24 - Swap Nodes in Pairs](24_SwapNodesInPairs_README.md) | Easy | Pointer Swap | O(n) | O(1) |
| 12 | [92 - Reverse Linked List II](92_ReverseLinkedListII_README.md) | Easy | Partial Reversal | O(n) | O(1) |

### Complex Operations
| # | Problem | Difficulty | Technique | Time | Space |
|---|---------|-----------|-----------|------|-------|
| 13 | [142 - Linked List Cycle II](142_LinkedListCycleII_README.md) | Easy | Floyd's Phase 2 | O(n) | O(1) |
| 14 | [19 - Remove Nth Node From End](19_RemoveNthNodeFromEnd_README.md) | Easy | Two Pointer Gap | O(n) | O(1) |
| 15 | [61 - Rotate List](61_RotateList_README.md) | Easy | Circle Connect | O(n) | O(1) |

## 🎯 Learning Path

### Beginner Path (Start Here)
1. **206** - Master basic reversal
2. **237** - Understand node deletion
3. **203** - Learn dummy node pattern
4. **21** - Practice two-pointer merging

### Core Techniques
5. **234** - Palindrome with slow/fast
6. **141** - Cycle detection basics
7. **160** - List intersection
8. **83** - Deduplication

### Advanced Challenges
9. **2** - Carry propagation
10. **876** - Middle finding
11. **24** - Node swapping
12. **92** - Partial reversal
13. **142** - Cycle finding position
14. **19** - Removal from end
15. **61** - List rotation

## 🔧 Key Techniques Reference

### Pointer Patterns
- **Two Pointers**: 141, 160, 21, 234, 876
- **Slow/Fast**: 141, 234, 876
- **Dummy Node**: 203, 21, 24, 92
- **In-place**: 206, 234, 83, 24, 92, 61

### Algorithms
- **Floyd's Cycle Detection**: 141, 142
- **Carry Propagation**: 2
- **Circle Connect & Cut**: 61

### Operations
- **Reversal**: 206, 92
- **Merging**: 21
- **Deletion**: 237, 203, 83
- **Cycle Handling**: 141, 142

## 📊 Complexity Summary

### Time Complexity
- **O(1)**: 237 (delete node in constant time)
- **O(n)**: All others (must traverse most/all nodes)

### Space Complexity
- **O(1)**: 206(iter), 234, 141, 237, 203, 160, 21, 83, 876, 24, 92, 142, 19, 61
- **O(n)**: 206(recursive), 2 (result list)

## ✅ Key Takeaways

### Essential Patterns
1. **Dummy Node**: Simplifies head operations
2. **Two Pointers**: Solve many linked list problems
3. **Floyd's Algorithm**: Elegant cycle detection
4. **Carry Tracking**: For arithmetic operations
5. **Circle Connection**: For rotations and reorganization

### Common Mistakes
- ❌ Forgetting to handle null cases
- ❌ Not using dummy for head operations
- ❌ Incorrect pointer manipulation
- ❌ Missing edge cases (single node, k=0)
- ❌ Not considering cycle possibilities

### Best Practices
- ✅ Always use dummy node when head may change
- ✅ Draw diagrams for pointer operations
- ✅ Test edge cases: empty, single, two nodes
- ✅ Use slow/fast for middle/cycle finding
- ✅ Consider in-place solutions for O(1) space

## 🎓 Related Concepts

- **Singly Linked Lists**: Basic structure
- **Doubly Linked Lists**: Bidirectional traversal
- **Circular Linked Lists**: Connection patterns
- **Stack & Queue**: Built on linked lists
- **Trees & Graphs**: Similar traversal patterns

## 💡 Interview Tips

1. **Always draw examples** before coding
2. **Discuss edge cases** upfront
3. **Space vs Time tradeoff** - explain choices
4. **Use dummy node** for cleaner code
5. **Test thoroughly** with edge cases
6. **Explain pointer movements** step by step
7. **Mention alternative approaches** if time allows

## 📈 Progression Challenge

**Master linked lists by:**
1. Solve all 15 problems
2. Implement recursive versions
3. Optimize space/time further
4. Combine multiple techniques
5. Create custom linked list class

---

**Last Updated**: April 24, 2026
**Total Problems**: 15
**Completion Status**: ✅ 100% (15/15)
**Average Difficulty**: Easy
**Primary Language**: Java


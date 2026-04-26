# LeetCode Easy Arrays - Top 15 Problems

## 📚 Complete Collection

This folder contains 15 carefully selected LeetCode easy-level array problems with complete Java implementations and detailed theory explanations.

## 🎯 Problem List

| # | Problem | Difficulty | Key Technique | Time | Space |
|---|---------|------------|-----------------|------|-------|
| 1 | [Two Sum](#1-two-sum) | Easy | Hash Map | O(n) | O(n) |
| 2 | [Remove Duplicates from Sorted Array](#26-remove-duplicates) | Easy | Two Pointer | O(n) | O(1) |
| 3 | [Best Time to Buy and Sell Stock](#121-best-time) | Easy | Greedy | O(n) | O(1) |
| 4 | [Rotate Array](#189-rotate-array) | Easy | Reversal | O(n) | O(1) |
| 5 | [Contains Duplicate](#217-contains-duplicate) | Easy | Hash Set | O(n) | O(n) |
| 6 | [Plus One](#66-plus-one) | Easy | Carry Propagation | O(n) | O(1)* |
| 7 | [Move Zeroes](#283-move-zeroes) | Easy | Two Pointer | O(n) | O(1) |
| 8 | [Maximum Subarray](#53-maximum-subarray) | Easy | Kadane's Algorithm | O(n) | O(1) |
| 9 | [Search Insert Position](#35-search-insert) | Easy | Binary Search | O(log n) | O(1) |
| 10 | [Remove Element](#27-remove-element) | Easy | Two Pointer | O(n) | O(1) |
| 11 | [Majority Element](#169-majority-element) | Easy | Boyer-Moore Voting | O(n) | O(1) |
| 12 | [Intersection of Two Arrays II](#350-intersection) | Easy | Hash Map | O(m+n) | O(min(m,n)) |
| 13 | [Single Number](#136-single-number) | Easy | XOR | O(n) | O(1) |
| 14 | [Merge Sorted Array](#88-merge-sorted) | Easy | Two Pointer | O(m+n) | O(1) |
| 15 | [Pascal's Triangle](#118-pascals-triangle) | Easy | Dynamic Programming | O(n²) | O(n²) |

## 📖 Detailed Problem Descriptions

### 1. Two Sum
**File**: `1_TwoSum.java` | **README**: `1_TwoSum_README.md`

Find two numbers in an array that add up to a target value. Uses HashMap for O(n) lookup.

**Optimal Approach**: Hash Map (track complements)
```
Input: [2, 7, 11, 15], target = 9
Output: [0, 1]
```

---

### 26. Remove Duplicates
**File**: `26_RemoveDuplicates.java` | **README**: `26_RemoveDuplicates_README.md`

Remove duplicates from sorted array in-place, keeping first occurrence.

**Optimal Approach**: Two Pointer technique
```
Input: [1, 1, 2, 2, 3]
Output: 3 (array becomes [1, 2, 3, _, _])
```

---

### 121. Best Time to Buy and Sell Stock
**File**: `121_BestTimeBuySellStock.java` | **README**: `121_BestTimeBuySellStock_README.md`

Find maximum profit by buying and selling stock once.

**Optimal Approach**: Track minimum price, calculate profit
```
Input: [7, 1, 5, 3, 6, 4]
Output: 5 (buy at 1, sell at 6)
```

---

### 189. Rotate Array
**File**: `189_RotateArray.java` | **README**: `189_RotateArray_README.md`

Rotate array to the right by k steps in-place.

**Optimal Approach**: Three reversal operations
```
Input: [1, 2, 3, 4, 5, 6, 7], k = 3
Output: [5, 6, 7, 1, 2, 3, 4]
```

---

### 217. Contains Duplicate
**File**: `217_ContainsDuplicate.java` | **README**: `217_ContainsDuplicate_README.md`

Check if array contains any duplicate element.

**Optimal Approach**: Hash Set (early return on first duplicate)
```
Input: [1, 2, 3, 1]
Output: true
```

---

### 66. Plus One
**File**: `66_PlusOne.java` | **README**: `66_PlusOne_README.md`

Increment a large integer represented as array by one.

**Optimal Approach**: Carry propagation from right to left
```
Input: [1, 2, 3]
Output: [1, 2, 4]
```

---

### 283. Move Zeroes
**File**: `283_MoveZeroes.java` | **README**: `283_MoveZeroes_README.md`

Move all zeros to end while maintaining relative order of non-zeros.

**Optimal Approach**: Two pointer (move non-zeros forward, fill with zeros)
```
Input: [0, 1, 0, 3, 12]
Output: [1, 3, 12, 0, 0]
```

---

### 53. Maximum Subarray
**File**: `53_MaximumSubarray.java` | **README**: `53_MaximumSubarray_README.md`

Find contiguous subarray with maximum sum.

**Optimal Approach**: Kadane's Algorithm
```
Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
Output: 6 (subarray [4, -1, 2, 1])
```

---

### 35. Search Insert Position
**File**: `35_SearchInsertPosition.java` | **README**: `35_SearchInsertPosition_README.md`

Find target index or insertion position in sorted array.

**Optimal Approach**: Binary Search (O(log n))
```
Input: [1, 3, 5, 6], target = 5
Output: 2

Input: [1, 3, 5, 6], target = 7
Output: 4
```

---

### 27. Remove Element
**File**: `27_RemoveElement.java` | **README**: `27_RemoveElement_README.md`

Remove all occurrences of value in-place and return count.

**Optimal Approach**: Two pointer (skip matching, move others forward)
```
Input: [3, 2, 2, 3], val = 3
Output: 2 (elements [2, 2])
```

---

### 169. Majority Element
**File**: `169_MajorityElement.java` | **README**: `169_MajorityElement_README.md`

Find element appearing more than ⌊n/2⌋ times.

**Optimal Approach**: Boyer-Moore Voting Algorithm
```
Input: [3, 2, 3]
Output: 3
```

---

### 350. Intersection of Two Arrays II
**File**: `350_IntersectionTwoArrays.java` | **README**: `350_IntersectionTwoArrays_README.md`

Find intersection of two arrays with duplicates.

**Optimal Approach**: Hash Map (frequency counting)
```
Input: [1, 2, 2, 1], [2, 2]
Output: [2, 2]
```

---

### 136. Single Number
**File**: `136_SingleNumber.java` | **README**: `136_SingleNumber_README.md`

Find single element when all others appear twice.

**Optimal Approach**: XOR (pairs cancel to 0)
```
Input: [2, 2, 1]
Output: 1
```

---

### 88. Merge Sorted Array
**File**: `88_MergeSortedArray.java` | **README**: `88_MergeSortedArray_README.md`

Merge two sorted arrays in-place into first array.

**Optimal Approach**: Two pointer from end (avoid overwriting)
```
Input: [1, 2, 3, 0, 0, 0], m=3, [2, 5, 6], n=3
Output: [1, 2, 2, 3, 5, 6]
```

---

### 118. Pascal's Triangle
**File**: `118_PascalsTriangle.java` | **README**: `118_PascalsTriangle_README.md`

Generate first n rows of Pascal's triangle.

**Optimal Approach**: Row by row construction
```
Input: 5
Output: [
  [1],
  [1, 1],
  [1, 2, 1],
  [1, 3, 3, 1],
  [1, 4, 6, 4, 1]
]
```

---

## 🎓 Learning Path

### Beginner Level
Start with these foundational problems:
- Two Sum (Hash Map basics)
- Contains Duplicate (Set operations)
- Move Zeroes (Two pointers)

### Intermediate Level
Progress to these problems:
- Remove Duplicates (In-place modification)
- Remove Element (Two pointers advanced)
- Best Time to Buy and Sell Stock (Greedy thinking)

### Advanced Level
Master these complex problems:
- Maximum Subarray (Kadane's Algorithm)
- Majority Element (Boyer-Moore)
- Single Number (Bit manipulation)
- Search Insert Position (Binary search)

### Specialized Techniques
Problems with unique approaches:
- Rotate Array (Reversal trick)
- Plus One (Carry handling)
- Merge Sorted Array (Backward approach)
- Pascal's Triangle (DP pattern)

## 💡 Key Techniques Reference

| Technique | Problems | Use Case |
|-----------|----------|----------|
| **Hash Map** | Two Sum, Intersection | Fast lookups, frequency counting |
| **Hash Set** | Contains Duplicate | Check uniqueness |
| **Two Pointer** | Remove Duplicates, Move Zeroes, Merge Sorted | In-place modifications |
| **Greedy** | Best Time to Buy and Sell | Optimal local choices |
| **Kadane's Algorithm** | Maximum Subarray | Best subarray problems |
| **Boyer-Moore** | Majority Element | Find majority in O(1) space |
| **Binary Search** | Search Insert Position | Sorted array O(log n) search |
| **XOR** | Single Number | Bit manipulation tricks |
| **Reversal** | Rotate Array | Array rearrangement |
| **Carry Propagation** | Plus One | Digit manipulation |
| **Dynamic Programming** | Pascal's Triangle | Build on previous results |

## 🚀 How to Use

1. **Read README First**: Each problem has a README with theory and examples
2. **Study the Solution**: Review the Java implementation
3. **Understand Complexity**: Check time and space complexity
4. **Test Cases**: Try the provided test cases
5. **Practice**: Modify and experiment with the code

## 📊 Complexity Comparison

### Time Complexity Range
- **O(log n)**: Binary Search
- **O(n)**: Most problems (Hash Map, Two Pointer, Greedy, etc.)
- **O(n log n)**: Sorting-based approaches
- **O(n²)**: Pascal's Triangle
- **O(n²)**: Brute force alternatives (not recommended)

### Space Complexity
- **O(1)**: Array modifications, Bit manipulation
- **O(n)**: Hash Map/Set, Results storage
- **O(n²)**: Pascal's Triangle (output size)

## ✅ Common Pitfalls to Avoid

1. **Array Index Out of Bounds**: Always check boundaries
2. **Modifying While Iterating**: Use two pointers or iterate backward
3. **Integer Overflow**: Use proper casting for large numbers
4. **Off-by-One Errors**: Careful with loop conditions
5. **Forgetting Edge Cases**: Empty arrays, single elements, etc.

## 📝 Notes

- All solutions follow Java conventions
- Comments explain key logic points
- Each README includes multiple test cases
- Time/Space complexity clearly stated
- Alternative approaches mentioned when applicable

## 🎯 Interview Preparation

These 15 problems cover:
- ✅ Core data structure concepts
- ✅ Multiple algorithmic techniques
- ✅ In-place modification patterns
- ✅ Different complexity trade-offs
- ✅ Common interview patterns

Mastering these problems will prepare you for:
- Technical coding interviews
- Algorithm problem-solving
- Real-world array manipulation
- Optimization techniques

Happy Learning! 🚀

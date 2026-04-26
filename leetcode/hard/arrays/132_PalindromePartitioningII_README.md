# LeetCode Problem 132: Palindrome Partitioning II

## Problem Statement
Given a string `s`, partition it such that every substring of the partition is a palindrome. Return the minimum number of cuts needed for a palindrome partitioning of `s`.

## Theory

### What is Palindrome Partitioning II?
This problem finds the minimum number of cuts to partition a string into palindromes using dynamic programming.

### Key Concepts:
- **DP State**: dp[i] = min cuts for s[0...i]
- **Palindrome Table**: isPalin[j][i] tracks palindromes
- **Space Optimization**: Identify palindromes on-the-fly
- **Transition**: If s[j...i] palindrome, dp[i] = min(dp[i], dp[j-1]+1)

### Algorithm Strategy:
1. For each position i:
   - Try all possible last palindrome s[j...i]
   - If s[j...i] is palindrome:
     - If j=0, entire substring is palindrome (0 cuts)
     - Else, dp[i] = min(dp[i], dp[j-1]+1)

## Example

### Input:
```
s = "nitin"
```

### Step-by-Step:
```
s = "nitin" (0-indexed)

i=0: s[0]='n'
  j=0: s[0:0]="n" palindrome, dp[0]=0

i=1: s[0:1]="ni"
  j=0: s[0:1]="ni" not palindrome
  j=1: s[1:1]="i" palindrome, dp[1]=1

i=2: s[0:2]="nit"
  j=0: "nit" not palindrome
  j=1: "it" not palindrome
  j=2: "t" palindrome, dp[2]=dp[1]+1=2

i=3: s[0:3]="niti"
  j=0: "niti" palindrome, dp[3]=0
  j=1: "iti" palindrome, dp[3]=min(0,dp[0]+1)=0
  j=3: "i" palindrome, dp[3]=min(0,dp[2]+1)=0

i=4: s[0:4]="nitin"
  j=0: "nitin" palindrome, dp[4]=0
  (already palindrome)

Result = 0 (entire string is palindrome)
```

### Output:
```
0  // "nitin" is already a palindrome, no cuts needed
```

## Java Implementation

### DP with Palindrome Table (Optimal - O(n²) time, O(n²) space):
```java
public int minCut(String s) {
    if (s == null || s.length() == 0) {
        return 0;
    }
    
    int n = s.length();
    boolean[][] isPalin = new boolean[n][n];
    int[] dp = new int[n];
    
    // dp[i] = minimum cuts needed for s[0...i]
    for (int i = 0; i < n; i++) {
        dp[i] = i; // worst case: cut between each character
        
        for (int j = 0; j <= i; j++) {
            if (s.charAt(i) == s.charAt(j) && (i - j <= 1 || isPalin[j + 1][i - 1])) {
                isPalin[j][i] = true;
                
                if (j == 0) {
                    dp[i] = 0; // s[0...i] is palindrome
                } else {
                    dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                }
            }
        }
    }
    
    return dp[n - 1];
}
```

### How It Works:
1. For each ending position i:
   - Initialize dp[i] = i (worst case)
   - For each starting position j:
     - Check if s[j...i] is palindrome
     - If yes, update dp[i]
2. Palindrome check: chars match and middle is palindrome
3. Return dp[n-1]

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| DP Palindrome Table | O(n²) | O(n²) | **Best** - Optimal |
| Memoization | O(n³) | O(n²) | Slower |
| Brute Force | O(n²*2^n) | O(n) | Exponential |

## Test Cases

```java
// Test 1: Already palindrome
String s1 = "nitin";
// Output: 0

// Test 2: No palindromes except singles
String s2 = "abcba";
// Output: 0

// Test 3: All different
String s3 = "abcd";
// Output: 3

// Test 4: Two same
String s4 = "aa";
// Output: 0

// Test 5: Complex case
String s5 = "abcccb";
// Output: 1
```

## Key Takeaways
- ✅ DP tracks minimum cuts for each prefix
- ✅ Palindrome table avoids recomputation
- ✅ Check palindromes on-the-fly
- ✅ Chars must match and middle palindrome
- ✅ O(n²) is optimal for this problem
- ✅ Handles all palindrome configurations

# LeetCode Problem 212: Word Search II

## Problem Statement
Given an `m x n` board of characters and a list of strings `words`, return all words on the board. Each word must be constructed from letters of sequentially adjacent cells, where adjacent cells are horizontally or vertically neighboring. The same letter cell may not be used more than once in one word.

## Theory

### What is Word Search II?
This problem finds all dictionary words in a 2D character grid using Trie and backtracking.

### Key Concepts:
- **Trie Data Structure**: Efficient prefix matching
- **Backtracking DFS**: Explore all paths from each cell
- **Visited Marking**: Use '#' to mark cells during search
- **Word Removal**: Mark found words to avoid duplicates

### Algorithm Strategy:
1. Build Trie from word list
2. For each cell, start DFS
3. Follow Trie path while moving in grid
4. When word found, add to result
5. Backtrack to explore other paths

## Example

### Input:
```
board = [["o","a","a","n"],
         ["e","t","a","e"],
         ["i","h","k","r"],
         ["i","f","l","v"]]
words = ["oath","pea","eat","rain"]
```

### Step-by-Step:
```
Trie built from words: oath, pea, eat, rain

Starting from (0,0)='o':
DFS follows Trie path
o → a → t → h → "oath" found ✓

Starting from (1,0)='e':
e → a → t → "eat" found ✓

"pea" and "rain" found similarly

Result: ["oath", "eat"]
(depending on paths available)
```

### Output:
```
["oath", "eat"]  // or different order
```

## Java Implementation

### Trie + DFS (Optimal - O(m*n*4^L) time, O(T+R) space):
```java
class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    String word = null;
}

public List<String> findWords(char[][] board, String[] words) {
    List<String> result = new ArrayList<>();
    if (board == null || board.length == 0 || words == null) {
        return result;
    }
    
    // Build Trie
    TrieNode root = new TrieNode();
    for (String word : words) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.word = word;
    }
    
    // DFS from each cell
    for (int i = 0; i < board.length; i++) {
        for (int j = 0; j < board[0].length; j++) {
            dfs(board, i, j, root, result);
        }
    }
    
    return result;
}

private void dfs(char[][] board, int i, int j, TrieNode node, List<String> result) {
    char c = board[i][j];
    
    if (!node.children.containsKey(c)) {
        return;
    }
    
    node = node.children.get(c);
    
    if (node.word != null) {
        result.add(node.word);
        node.word = null;
    }
    
    board[i][j] = '#';
    
    int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    for (int[] dir : directions) {
        int ni = i + dir[0];
        int nj = j + dir[1];
        if (ni >= 0 && ni < board.length && nj >= 0 && nj < board[0].length) {
            dfs(board, ni, nj, node, result);
        }
    }
    
    board[i][j] = c;
}
```

### How It Works:
1. Build Trie from all words
2. DFS from each board cell
3. Follow Trie while moving in 4 directions
4. When Trie node has word, add to result
5. Mark found words to avoid duplicates
6. Backtrack by restoring board cell

## Complexity Analysis

| Approach | Time | Space | Notes |
|----------|------|-------|-------|
| Trie + DFS | O(m*n*4^L) | O(T+R) | **Best** - Optimal |
| Hash Set + DFS | O(m*n*4^L * k) | O(k+R) | Slower |
| BFS | O(m*n*4^L) | O(m*n) | More space |

## Test Cases

```java
// Test 1: Basic case
char[][] board1 = {{'o','a','a','n'},
                   {'e','t','a','e'},
                   {'i','h','k','r'},
                   {'i','f','l','v'}};
String[] words1 = {"oath","pea","eat","rain"};
// Output: ["eat", "oath"]

// Test 2: Single letter
char[][] board2 = {{'a'}};
String[] words2 = {"a"};
// Output: ["a"]

// Test 3: No words found
char[][] board3 = {{'a','b'},
                   {'c','d'}};
String[] words3 = {"xyz"};
// Output: []

// Test 4: Longer words
char[][] board4 = {{'a','b','c'},
                   {'d','e','f'},
                   {'g','h','i'}};
String[] words4 = {"abc", "def"};
// Output: ["abc", "def"]

// Test 5: Overlapping words
char[][] board5 = {{'a','b'},
                   {'a','a'}};
String[] words5 = {"ab", "ba", "aab"};
// Output: ["ab", "ba", "aab"]
```

## Key Takeaways
- ✅ Trie enables efficient prefix matching
- ✅ DFS explores all board paths
- ✅ Backtracking maintains board state
- ✅ Mark words as found to avoid duplicates
- ✅ Use '#' for visited tracking
- ✅ Time complexity depends on word length

/**
 * LeetCode Problem: Word Search II
 * Problem Number: 212
 * Difficulty: Hard
 */

import java.util.*;

public class WordSearchII {
    
    class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        String word = null;
    }
    
    /**
     * Trie + DFS Backtracking
     * Time Complexity: O(m * n * 4^L) where L is word length
     * Space Complexity: O(T + R) where T is Trie size, R is result size
     */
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
            node.word = null; // Mark as found to avoid duplicates
        }
        
        board[i][j] = '#'; // Mark as visited
        
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        for (int[] dir : directions) {
            int ni = i + dir[0];
            int nj = j + dir[1];
            if (ni >= 0 && ni < board.length && nj >= 0 && nj < board[0].length) {
                dfs(board, ni, nj, node, result);
            }
        }
        
        board[i][j] = c; // Backtrack
    }
    
    public static void main(String[] args) {
        WordSearchII solution = new WordSearchII();
        
        char[][] board = {
            {'o', 'a', 'a', 'n'},
            {'e', 't', 'a', 'e'},
            {'i', 'h', 'k', 'r'},
            {'i', 'f', 'l', 'v'}
        };
        String[] words = {"oath", "pea", "eat", "rain"};
        
        List<String> result = solution.findWords(board, words);
        System.out.println("Found words: " + result);
    }
}

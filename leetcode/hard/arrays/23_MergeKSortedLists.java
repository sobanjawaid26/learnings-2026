/**
 * LeetCode Problem: Merge k Sorted Lists (Array variant with heaps)
 * Problem Number: 23
 * Difficulty: Hard
 */

import java.util.*;

public class MergeKSortedLists {
    
    /**
     * Min Heap Approach
     * Time Complexity: O(n log k) where n = total elements, k = number of lists
     * Space Complexity: O(k)
     */
    public int[] mergeKSortedArrays(int[][] arrays) {
        if (arrays == null || arrays.length == 0) {
            return new int[0];
        }
        
        // Min heap to store {value, arrayIndex, elementIndex}
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        int totalElements = 0;
        
        // Add first element from each array to heap
        for (int i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                minHeap.offer(new int[]{arrays[i][0], i, 0});
                totalElements += arrays[i].length;
            }
        }
        
        int[] result = new int[totalElements];
        int idx = 0;
        
        // Extract min and add next element from same array
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int value = current[0];
            int arrayIdx = current[1];
            int elementIdx = current[2];
            
            result[idx++] = value;
            
            // Add next element from same array
            if (elementIdx + 1 < arrays[arrayIdx].length) {
                minHeap.offer(new int[]{arrays[arrayIdx][elementIdx + 1], arrayIdx, elementIdx + 1});
            }
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        MergeKSortedLists solution = new MergeKSortedLists();
        
        int[][] arrays = {{1, 3, 5}, {2, 4, 6}, {0, 9, 10}};
        int[] result = solution.mergeKSortedArrays(arrays);
        
        System.out.println("Merged array: " + Arrays.toString(result));
    }
}

/**
 * LeetCode Problem: Merge Sorted Array
 * Problem Number: 88
 * Difficulty: Easy
 */

public class MergeSortedArray {
    
    /**
     * Two Pointer Approach (Backward)
     * Time Complexity: O(m + n)
     * Space Complexity: O(1)
     * 
     * Fill from the end to avoid overwriting elements
     */
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;           // Pointer for nums1 elements
        int p2 = n - 1;           // Pointer for nums2 elements
        int p = m + n - 1;        // Pointer for final position in nums1
        
        // Merge from end to beginning
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }
        
        // If nums2 has remaining elements, copy them
        // (No need to copy remaining nums1 elements as they're already in place)
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }
    
    public static void main(String[] args) {
        MergeSortedArray solution = new MergeSortedArray();
        
        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};
        solution.merge(nums1, 3, nums2, 3);
        
        System.out.print("Merged array: ");
        for (int num : nums1) {
            System.out.print(num + " ");
        }
    }
}

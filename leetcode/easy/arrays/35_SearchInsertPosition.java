/**
 * LeetCode Problem: Search Insert Position
 * Problem Number: 35
 * Difficulty: Easy
 */

public class SearchInsertPosition {
    
    /**
     * Binary Search Approach
     * Time Complexity: O(log n)
     * Space Complexity: O(1)
     */
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        // If not found, left is the insert position
        return left;
    }
    
    public static void main(String[] args) {
        SearchInsertPosition solution = new SearchInsertPosition();
        
        int[] nums = {1, 3, 5, 6};
        int target = 5;
        System.out.println("Insert position: " + solution.searchInsert(nums, target));
        
        target = 7;
        System.out.println("Insert position: " + solution.searchInsert(nums, target));
    }
}

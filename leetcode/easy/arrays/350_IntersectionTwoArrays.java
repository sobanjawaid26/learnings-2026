/**
 * LeetCode Problem: Intersection of Two Arrays II
 * Problem Number: 350
 * Difficulty: Easy
 */

public class IntersectionTwoArrays {
    
    /**
     * Hash Map Approach
     * Time Complexity: O(m + n)
     * Space Complexity: O(min(m, n))
     */
    public int[] intersect(int[] nums1, int[] nums2) {
        java.util.Map<Integer, Integer> map = new java.util.HashMap<>();
        
        // Count elements in first array
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        java.util.List<Integer> result = new java.util.ArrayList<>();
        
        // Find common elements
        for (int num : nums2) {
            if (map.containsKey(num) && map.get(num) > 0) {
                result.add(num);
                map.put(num, map.get(num) - 1);
            }
        }
        
        int[] output = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            output[i] = result.get(i);
        }
        
        return output;
    }
    
    public static void main(String[] args) {
        IntersectionTwoArrays solution = new IntersectionTwoArrays();
        
        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};
        int[] result = solution.intersect(nums1, nums2);
        
        System.out.print("Intersection: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}

import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store frequency of nums1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Store common elements
        int[] ans = new int[Math.min(nums1.length, nums2.length)];
        int index = 0;

        for (int num : nums2) {

            if (map.getOrDefault(num, 0) > 0) {

                ans[index++] = num;

                map.put(num, map.get(num) - 1);
            }
        }

        return Arrays.copyOf(ans, index);
    }
}
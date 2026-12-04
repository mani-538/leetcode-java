
import java.util.*;

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count elements in nums1
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Find common elements
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : nums2) {

            if (map.getOrDefault(num, 0) > 0) {

                result.add(num);

                map.put(num, map.get(num) - 1);
            }
        }

        // Step 3: Convert ArrayList to int[]
        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }
}

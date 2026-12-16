import java.util.HashMap;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> ele = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            if (ele.containsKey(nums[i])) {
                int prevIndex = ele.get(nums[i]);
                if (i - prevIndex <= k) {
                    return true;
                }
            }
            ele.put(nums[i], i);
        }

        return false;
    }
}

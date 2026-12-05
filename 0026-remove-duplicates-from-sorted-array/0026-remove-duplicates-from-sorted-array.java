import java.util.*;

class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        
        for (int i = 0; i < nums.length; i++) {
            if (seen.contains(nums[i])) {
                nums[i] = Integer.MAX_VALUE;
            } else {
                seen.add(nums[i]);
            }
        }
        
        Arrays.sort(nums);
        return seen.size();
    }
}

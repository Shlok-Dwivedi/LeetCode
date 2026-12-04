class Solution {
    public int minStartValue(int[] nums) {
        int best_start=1;
        int curr=1;
        for(int i=0;i<nums.length;i++){
            curr=curr+nums[i];
            if(curr<1){
                best_start+=Math.abs(curr)+1;
                curr=1;
            }
        }
        return best_start;
    }
}
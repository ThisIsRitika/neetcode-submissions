class Solution {
    public int maxSubArray(int[] nums) {
        int res=nums[0];

        int maxEnding=nums[0];

        for(int i=1;i<nums.length;i++){
            //if the previous ending is -ve then adding nums[i] is basically subtracting 
            //if the maxEnding is -ve and nums[i] is also -ve than the sum will be greater than nums[i] so the subarray continues
            //else nums[i] will be greater thus start of a new subarray
            maxEnding=Math.max(maxEnding+nums[i],nums[i]);

            res=Math.max(res,maxEnding);
        }

        return res;
    }
}

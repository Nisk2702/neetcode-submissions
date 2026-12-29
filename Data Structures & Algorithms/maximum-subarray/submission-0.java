class Solution {
    public int maxSubArray(int[] nums) {

        int currSum = nums[0];
        int maxS = nums[0];

        for(int i = 1; i< nums.length; i++){
            currSum = Math.max( nums[i], currSum + nums[i]);
            maxS = Math.max( currSum, maxS);
        }

        return maxS;

        
    }
}

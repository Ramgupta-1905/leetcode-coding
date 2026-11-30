class Solution {
    public int[] leftRightDifference(int[] nums) {
        int leftSum = 0;
        int rightSum =0;
        for(int x: nums)
            rightSum+=x;
        int[] res = new int[nums.length];
        int index = -1;
        for(int i = 0;i<nums.length;i++){
            
            rightSum -=nums[i];
            res[i] = Math.abs(leftSum-rightSum);
            leftSum +=nums[i];
        }
        return res;
    }
}
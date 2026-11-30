class Solution {
    public int pivotIndex(int[] nums) {
        int leftSum = 0;
        int rightSum =0;
        for(int x: nums)
            rightSum+=x;
        
        int index = -1;
        for(int i = 0;i<nums.length;i++){
            
            rightSum -=nums[i];
            if(leftSum == rightSum){
                index = i;
                break;
            }
            leftSum +=nums[i];
        }
        return index;
    }
}
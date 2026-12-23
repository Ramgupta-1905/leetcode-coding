class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int start =0 ;
        int end = k;
        double sum =0;
        for(int i =0;i<k;i++)
            sum +=nums[i];
        double max = sum/k;
        while(end<nums.length){
                sum = sum-nums[start]+nums[end];
                if(max < sum/k) max = sum/k;
                start++;
                end++;
        }
        return max;
    }
}
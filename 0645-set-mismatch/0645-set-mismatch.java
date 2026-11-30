class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] freq = new int[nums.length+1];
        for(int x :nums)
            freq[x] +=1;
        int[] res = new int[2];
        for(int i =1 ;i<freq.length;i++){
            if(freq[i] ==2)
                res[0] = i;
            if(freq[i] == 0)
                res[1] = i;
        }
        return res;
    }
}
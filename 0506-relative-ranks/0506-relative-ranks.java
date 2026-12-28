class Solution {
    public String[] findRelativeRanks(int[] score) {
        Map<Integer,Integer> map = new TreeMap<>(Collections.reverseOrder());
        for(int i =0;i<score.length;i++){
            map.put(score[i],i);
        }
        String[] answer = new String[score.length];
        int i = 1;
        for(int x : map.keySet()){
            if(i == 1)
                answer[map.get(x)] = "Gold Medal";
            else if(i == 2)
                answer[map.get(x)] = "Silver Medal";
            else if(i == 3)
                answer[map.get(x)] = "Bronze Medal";
            else
              answer[map.get(x)] = "" +i;
            i++;
        }
        return answer;
    }
}
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] status = new boolean[100];
        List<Integer> res = new ArrayList<>();
        for(int x: bulbs){
            status[x-1] = !status[x-1];
        }
        for(int i =0;i<status.length;i++){
            if(status[i]) res.add(i+1);
        }
        return res;
    }
}
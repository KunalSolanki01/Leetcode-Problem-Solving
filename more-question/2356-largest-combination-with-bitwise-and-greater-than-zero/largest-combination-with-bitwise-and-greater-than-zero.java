class Solution {
    public int largestCombination(int[] arr) {
        int n = arr.length;
        int max = 0;
        for(int i=0;i<32;i++){
            int cur = 0;
            for(int x:arr){
                if((x&(1<<i)) != 0) cur++;
            }
            max = Math.max(max,cur);
        }
        return max;
    }
}
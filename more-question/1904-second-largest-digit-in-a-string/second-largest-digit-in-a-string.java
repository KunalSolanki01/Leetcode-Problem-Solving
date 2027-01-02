class Solution {
    public int secondHighest(String s) {
        int max = -1,secondM = -1;
        for(char c:s.toCharArray()){
            if(c>='0' && c<='9'){
                int val = c-'0';
                if(max<val){
                    secondM = max;
                    max = val;
                }else if(val < max && secondM < val) secondM = val;
            }
        }
        return secondM;
    }
}
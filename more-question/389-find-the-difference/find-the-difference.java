class Solution {
    public char findTheDifference(String s, String t) {
        String x = s+t;
        char val = 0;
        for(int i=0;i<x.length();i++){
            val^=x.charAt(i);
        }
        return val;
    }
}
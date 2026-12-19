class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int k = 0;
        for(int i=0;i<n;i++){
            String x = words[i];
            for(int j=0;j<x.length();j++){
                if(k<s.length() && s.charAt(k)==x.charAt(j)){
                    k++;
                    continue;
                }
                return false;
            }
            if(k==s.length()) return true;
        }
        return false;
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i=0;i<n;i++){
            if(i<=n-i-1){
                if(s.charAt(i)==s.charAt(n-i-1)) return i;
            } 
            else break;
        }
        return -1;
    }
}
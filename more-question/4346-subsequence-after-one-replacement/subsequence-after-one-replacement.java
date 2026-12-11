class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        String[] arr = {s,t};
        int[] pre = new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m && t.charAt(j)!=s.charAt(i)) j++;
            if(j==m) pre[i] = -1;
            else{
                pre[i] = j;
                j++;
            }
        }
        int[] suf = new int[n];
        j = m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0 && t.charAt(j)!=s.charAt(i)) j--;
            if(j<0) suf[i] = -1;
            else{
                suf[i] = j;
                j--;
            }
        }
        for(int i=0;i<n;i++){
            int l = -1;
            if(i>0){
                if(pre[i-1]==-1) continue;
                l = pre[i-1];
            }
            int r = m;
            if(i<n-1){
                if(suf[i+1]==-1) continue;
                r = suf[i+1];
            }
            if(r-l>=2) return true;
        }
        return false;
    }
}
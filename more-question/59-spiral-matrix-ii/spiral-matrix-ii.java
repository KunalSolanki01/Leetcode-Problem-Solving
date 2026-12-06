class Solution {
    public int[][] generateMatrix(int n) {
        int [][]ans = new int[n][n];
        int count = 1;
        int srow=0;
        int erow=n-1;
        int scol=0;
        int ecol=n-1;
        while(srow<=erow && scol<=ecol){
            // starting row
            for(int i=scol;i<=ecol;i++){
                ans[srow][i] = count++;
            }
            srow++;
            // ending col
            for(int i=srow;i<=erow;i++){
                ans[i][ecol] = count++;
            }
            ecol--;
            // ending row
            if(srow<=erow)
            {
                for(int i=ecol;i>=scol;i--){
                    ans[erow][i] = count++;
                }
                erow--;
            }
            if(scol<=ecol){
                for(int i=erow;i>=srow;i--){
                    ans[i][scol] = count++;
                }
                scol++;
            }
        }
        return ans;
    }
}
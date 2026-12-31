class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = speed.length;
        int[][] mat = new int[n][2];
        for(int i=0;i<n;i++){
            mat[i][0] = position[i];
            mat[i][1] = speed[i];
        }
        Arrays.sort(mat,(a,b)->b[0]-a[0]);
        int ans = 0;
        double maxT = 0;
        for(int []x:mat){
            double time = (double)(target-x[0])/x[1];
            if(time>maxT){
                ans++;
                maxT = time;
            }
        }
        return ans;
    }
}
class Solution {
    public int largestRectangleArea(int[] nums) {
        int n = nums.length;
        int []nse = NSE(nums,n);
        int []pse = PSE(nums,n);
        int ans = -1;
        for(int i=0;i<n;i++){
            int ar = (nse[i]-pse[i]-1)*nums[i];
            ans = Math.max(ans,ar);
        }
        return ans;
    }
    int[] NSE(int []nums,int n){
        int[]nse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            if(!st.isEmpty()) nse[i] = st.peek();
            else nse[i] = n;
            st.push(i);
        }
        return nse;
    }
    int[] PSE(int []nums,int n){
        int []pse = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && nums[st.peek()]>=nums[i]) st.pop();
            if(!st.isEmpty()) pse[i] = st.peek();
            else pse[i] = -1;
            st.push(i);
        }
        return pse;
    }
}
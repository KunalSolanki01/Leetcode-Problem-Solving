class Solution {
    public void helper(List<List<Integer>> ans,int[] nums){
        int n = nums.length;
        int msk = 1<<n;
        for(int k = 0;k<msk; k++){
            List<Integer> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                if((k & (1<<i))!=0){
                    temp.add(nums[i]);
                }
            }
            ans.add(temp);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        helper(ans,nums);
        return ans;
    }
}
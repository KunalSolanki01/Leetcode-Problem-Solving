class Solution {
    void f(int []nums,List<List<Integer>> ans){
        int n = nums.length;
        for(int j=0;j<(1<<n);j++){
            List<Integer> temp = new ArrayList<>();
            for(int i=0;i<n;i++){
                if((j&(1<<i))!=0){
                    temp.add(nums[i]);
                }
            }
            if(!ans.contains(temp)) ans.add(temp);
        }
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        f(nums,ans);
        return ans;
    }
}
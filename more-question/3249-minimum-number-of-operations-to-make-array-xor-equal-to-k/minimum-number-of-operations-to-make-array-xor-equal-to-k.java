class Solution {
    public int minOperations(int[] nums, int k) {
        int n = nums.length;
        for(int i: nums) k^=i;
        return Integer.bitCount(k);
    }
}
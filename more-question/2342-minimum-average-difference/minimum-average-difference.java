class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0;
        long ans = Long.MAX_VALUE;
        int idx = -1;
        long temp = 0;
        for (int i : nums) {
            sum += i;
        }
        for (int i = 0; i < n; i++) {
            temp += nums[i];
            sum -= nums[i];
            long leftAvg = temp / (i + 1);
            long rightAvg = (n - i - 1 == 0) ? 0 : (sum / (n - i - 1));
            long cur = Math.abs(leftAvg - rightAvg);
            if (ans > cur) {
                ans = cur;
                idx = i;
            }
        }
        return idx;
    }
}

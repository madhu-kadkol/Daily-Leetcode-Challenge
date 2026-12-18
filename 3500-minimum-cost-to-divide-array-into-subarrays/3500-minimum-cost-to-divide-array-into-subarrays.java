class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;
        for (int end = 1; end <= n; end++) {
            for (int start = 0; start < end; start++) {
                long segmentCost = prefixCost[end] - prefixCost[start];
                long currentCost = dp[start]
                        + prefixNums[end] * segmentCost
                        + (long) k * (prefixCost[n] - prefixCost[start]);

                dp[end] = Math.min(dp[end], currentCost);
            }
        }
        return dp[n];
    }
}
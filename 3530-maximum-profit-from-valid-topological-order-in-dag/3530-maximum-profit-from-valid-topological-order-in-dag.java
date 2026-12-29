class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisites = new int[n];
        for (int[] edge : edges) {
            prerequisites[edge[1]] |= 1 << edge[0];
        }
        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];
        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;
            for (int node = 0; node < n; node++) {
                int bit = 1 << node;
                if ((mask & bit) == 0 &&
                    (mask & prerequisites[node]) == prerequisites[node]) {
                    int nextMask = mask | bit;
                    dp[nextMask] = Math.max(
                        dp[nextMask],
                        dp[mask] + score[node] * position
                    );
                }
            }
        }
        return dp[totalMasks - 1];
    }
}
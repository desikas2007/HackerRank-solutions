class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        
        for (int l = n - 1; l >= 0; l--) {
            dp[l] = Long.MAX_VALUE;
            long suffixCost = prefCost[n] - prefCost[l];
            
            for (int r = l; r < n; r++) {
                long subCost = prefCost[r + 1] - prefCost[l];
                long currentCost = prefNum[r + 1] * subCost + (long) k * suffixCost + dp[r + 1];
                dp[l] = Math.min(dp[l], currentCost);
            }
        }

        return dp[0];
    }
}

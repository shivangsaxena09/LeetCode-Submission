class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] prefNum = new long[n + 1];
        long[] prefCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefNum[i + 1] = prefNum[i] + nums[i];
            prefCost[i + 1] = prefCost[i] + cost[i];
        }

        long totalCost = prefCost[n];
        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            long best = Long.MAX_VALUE;
            for (int j = i; j < n; j++) {
                long cur = (prefNum[j + 1] + k) * (prefCost[j + 1] - prefCost[i]);
                long next = dp[j + 1] + k * (totalCost - prefCost[j + 1]);
                long candidate = cur + next;
                if (candidate < best) {
                    best = candidate;
                }
            }
            dp[i] = best;
        }

        return dp[0];
    }
}
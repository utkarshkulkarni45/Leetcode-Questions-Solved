
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] sum = new long[n + 1];
        long[] costSum = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + nums[i];
            costSum[i + 1] = costSum[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        java.util.Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long current =
                    dp[j]
                    + sum[i] * (costSum[i] - costSum[j])
                    + (long) k * (costSum[n] - costSum[j]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}


class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        // Store prerequisites for every node
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int size = 1 << n;

        // dp[mask] = maximum profit for selected nodes
        long[] dp = new long[size];

        java.util.Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {

            if (dp[mask] == -1)
                continue;

            // Number of nodes already processed
            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {

                // Skip already processed nodes
                if ((mask & (1 << i)) != 0)
                    continue;

                // Check whether all prerequisites are processed
                if ((mask & prereq[i]) == prereq[i]) {

                    int newMask = mask | (1 << i);

                    long profit = dp[mask]
                            + (long) score[i] * position;

                    dp[newMask] = Math.max(
                            dp[newMask], profit
                    );
                }
            }
        }

        return (int) dp[size - 1];
    }
}

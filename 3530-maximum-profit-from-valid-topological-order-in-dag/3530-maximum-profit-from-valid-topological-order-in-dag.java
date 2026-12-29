
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int total = 1 << n;
        // Har node ke prerequisites store karenge
        int[] pre = new int[n];

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];

            // v se pehle u process hona chahiye
            pre[v] |= (1 << u);
        }

        // dp[mask] = maximum profit
        long[] dp = new long[total];
        // Initially sab states unreachable hain
        java.util.Arrays.fill(dp, -1);
        // Koi node process nahi hua
        dp[0] = 0;
        for (int mask = 0; mask < total; mask++) {
            // Agar state reachable nahi hai toh skip
            if (dp[mask] == -1) {
                continue;
            }
            // Next position = processed nodes + 1
            int pos = Integer.bitCount(mask) + 1;

            // Har node check karenge
            for (int i = 0; i < n; i++) {
                // Check node already processed hai ya nahi
                if ((mask & (1 << i)) != 0) {
                    continue;
                }
                // Check saare prerequisites complete hain ya nahi
                if ((pre[i] & mask) != pre[i]) {
                    continue;
                }
                // Node ko process karne ke baad new mask
                int newMask = mask | (1 << i);
                // Current profit calculate
                long profit = dp[mask] + (long) score[i] * pos;
                // Maximum profit update
                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }
        return (int) dp[total - 1];
    }
}

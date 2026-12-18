
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n+1];
        long[] prefixCost = new long[n+1];

        // Dono arrays ka prefix sum calculate karenge
        for (int i=0; i<n; i++) {
            prefixNums[i+1] = prefixNums[i] + nums[i];
            prefixCost[i+1] = prefixCost[i] + cost[i];
        }

        // dp[i] = index i se end tak ka minimum cost
        long[] dp = new long[n+1];

        // Last se start karenge
        for (int i=n-1; i>=0; i--) {

            dp[i] = Long.MAX_VALUE;

            // Current subarray ka ending point try karenge
            for (int j=i; j<n; j++) {

                // Current subarray ke nums ka prefix sum
                long first = prefixNums[j+1];

                // Current subarray ke cost ka sum
                long second = prefixCost[j+1]-prefixCost[i];

                // K ka contribution
                long third = (long) k*(prefixCost[n]-prefixCost[i]);

                // Current division ka total cost
                long total = first*second +third + dp[j+1];
                // Minimum answer update karenge
                dp[i] = Math.min(dp[i], total);
            }
        }
        return dp[0];
    }
}

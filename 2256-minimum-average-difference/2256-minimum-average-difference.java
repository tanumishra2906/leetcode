class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long totalSum = 0;
        long leftSum = 0;
        // Poore array ka sum nikalenge
        for (int num : nums) {
            totalSum += num;
        }
        long minDiff = Long.MAX_VALUE;
        int ans = 0;

        // Har index ke liye difference check karenge
        for (int i = 0; i < n; i++) {

            // Current element ko left sum mein add karo
            leftSum += nums[i];

            // Total mein se left sum hata do
            long rightSum = totalSum - leftSum;
            // Left part ka average
            long leftAvg = leftSum / (i + 1);
            // Right part ka average initially 0
            long rightAvg = 0;
            // Agar right side mein elements present hain
            if (n - i - 1 > 0) {
                rightAvg = rightSum / (n - i - 1);
            }
            // Dono averages ka absolute difference
            long diff = Math.abs(leftAvg - rightAvg);
            // Agar pehle se chhota difference mila
            if (diff < minDiff) {
                minDiff = diff;
                // Us index ko store kar lo
                ans = i;
            }
        }
        return ans;
    }
}
class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        // Har index se subarray start karenge
        for (int i=0; i<nums.length; i++) {
            int min=nums[i];
            int max=nums[i];
            // i ke aage ke elements check karenge
            for (int j=i; j<nums.length; j++) {

                // Minimum aur maximum update karenge
                min = Math.min(min,nums[j]);
                max = Math.max(max,nums[j]);
                // Current subarray ka range add karenge
                sum += (max-min);
            }
        }
        return sum;
    }
}

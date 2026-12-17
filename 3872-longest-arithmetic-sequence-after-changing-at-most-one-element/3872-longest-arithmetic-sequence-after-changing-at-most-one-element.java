
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n<=2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        // left[i] = index i par end hone wali
        // arithmetic subarray ki maximum length

        left[0] = 1;

        for (int i=1; i<n; i++) {
            left[i] = 2;

            if (i >= 2 && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i-1] + 1;
            }
        }

        // right[i] = index i se start hone wali
        // arithmetic subarray ki maximum length

        right[n - 1] = 1;
        for (int i = n-2; i>=0; i--) {
            right[i] = 2;
            if (i + 2 < n && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i+1]+1;
            }
        }

        int ans = 2;

        // Bina replacement ke maximum length bhi check karenge
        for (int i=0; i<n; i++) {
            ans = Math.max(ans, left[i]);
            ans = Math.max(ans, right[i]);
        }

        // IMPORTANT: Last element ko replace karna
        // Ek element ka replacement karke left part extend kar sakte hain
        ans = Math.max(ans, left[n-2]+1);

        // First element ko replace karke right part extend kar sakte hain
        ans = Math.max(ans, right[1]+1);

        // Ab middle elements ko replace karke check karenge
        for (int i=1; i<n-1; i++) {

            // Dono neighbours ke beech required difference
            int diff = nums[i+1] - nums[i-1];

            // Beech mein integer value tabhi milegi
            // jab difference even ho
            if (diff % 2 == 0) {

                int d = diff/2;

                int l = 1;
                int r = 1;

                // Left side ka difference same hona chahiye
                if (i >= 2 && nums[i-1] - nums[i-2] == d) {

                    l = left[i - 1];
                }

                // Right side ka difference same hona chahiye
                if (i + 2 < n && nums[i+2] - nums[i+1] == d) {

                    r = right[i+1];
                }

                // Left + replaced element + Right
                ans = Math.max(ans, l+1+r);
            }

            // Sirf left side ko extend karna
            ans = Math.max(ans, left[i-1]+1);

            // Sirf right side ko extend karna
            ans = Math.max(ans, right[i + 1] + 1);
        }

        return ans;
    }
}


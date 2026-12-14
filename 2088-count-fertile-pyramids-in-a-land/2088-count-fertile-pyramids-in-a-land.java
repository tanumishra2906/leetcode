class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;
        int[][] dp = new int[m][n];
        // Normal pyramids: bottom se top jayenge
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0)
                    continue;
                dp[i][j] = 1;
                // Check karo neeche ke 3 cells exist karte hain
                if (i<m-1 && j>0 && j<n-1) {

                    int left = dp[i+1][j-1];
                    int mid = dp[i+1][j];
                    int right = dp[i+1][j+1];
                    dp[i][j] = 1 + Math.min(left,Math.min(mid, right));
                }

                count += dp[i][j] - 1;
            }
        }

        // Inverse pyramids ke liye naya DP array
        dp = new int[m][n];
        // Inverse pyramids: top se bottom jayenge
        for (int i=0; i<m; i++) {
            for (int j = 0; j<n; j++) {
                if (grid[i][j] == 0)
                    continue;
                dp[i][j] = 1;
                // Check karo upar ke 3 cells exist karte hain
                if (i>0 && j>0 && j<n-1){

                    int left = dp[i-1][j-1];
                    int mid = dp[i-1][j];
                    int right = dp[i-1][j+1];
                    dp[i][j] =1+Math.min(left,Math.min(mid, right));
                }
                count +=dp[i][j]-1;
            }
        }
        return count;
    }
}
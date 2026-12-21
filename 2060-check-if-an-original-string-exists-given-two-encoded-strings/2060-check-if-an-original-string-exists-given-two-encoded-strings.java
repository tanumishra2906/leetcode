
class Solution {
    Boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new Boolean[s1.length()+1][s2.length()+1][2001];

        return dfs(s1, s2, 0, 0, 1000);
    }

    boolean dfs(String s1, String s2, int i, int j, int diff) {

        int d = diff - 1000;

        if (i == s1.length() && j == s2.length()) {
            return d == 0;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        boolean ans = false;

        // Case 1: s1 mein digit hai
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < s1.length() &&
                 k < i+3 && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k)-'0');

                if (dfs(s1, s2, k+1, j, diff+num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Case 2: s2 mein digit hai
        if (!ans && j < s2.length() &&
            Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < s2.length() &&
                 k < j+3 && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k)-'0');

                if (dfs(s1, s2, i, k+1, diff-num)) {
                    ans = true;
                    break;
                }
            }
        }

        // Case 3: s1 ke extra characters hain
        // Isliye s2 ka ek letter consume karo
        if (!ans && d > 0 && j < s2.length() &&
            !Character.isDigit(s2.charAt(j))) {

            ans = dfs(s1, s2, i, j+1, diff-1);
        }

        // Case 4: s2 ke extra characters hain
        // Isliye s1 ka ek letter consume karo
        if (!ans && d < 0 && i < s1.length() &&
            !Character.isDigit(s1.charAt(i))) {

            ans = dfs(s1, s2, i+1, j, diff+1);
        }

        // Case 5: Dono letters compare karo
        if (!ans && d == 0 && i < s1.length() &&
            j < s2.length() &&
            !Character.isDigit(s1.charAt(i)) &&
            !Character.isDigit(s2.charAt(j))) {

            if (s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i+1, j+1, diff);
            }
        }

        dp[i][j][diff] = ans;

        return ans;
    }
}



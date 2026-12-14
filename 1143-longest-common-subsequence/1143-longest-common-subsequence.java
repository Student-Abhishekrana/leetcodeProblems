class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int memo[][] = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                memo[i][j] = -1;
            }
        }

        return lcs(text1, n, text2, m, memo);
        
    }

    private int lcs(String s1, int n, String s2, int m, int[][] memo) {
    


        if (n == 0 || m == 0) {
            return 0;
        }
        if (memo[n][m] != -1) {
            return memo[n][m];
        }
        
        if (s1.charAt(n - 1) == s2.charAt(m - 1)) {
            memo[n][m] = 1 + lcs(s1, n - 1, s2, m - 1, memo);
        } else {

            int ans1 = lcs(s1, n - 1, s2, m, memo);
            int ans2 = lcs(s1, n, s2, m - 1, memo);
            memo[n][m] = Math.max(ans1, ans2);
            
        }
        return memo[n][m];
    }

}
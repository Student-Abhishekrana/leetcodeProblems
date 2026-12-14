class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();

        if (m > n) {
            return longestCommonSubsequence(text2, text1);
        }

        int memo[][] = new int[n + 1][m + 1];

        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                if (i == 0 || j == 0) {
                    memo[i][j] = 0;
                }
            }
        }

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (text1.charAt(i-1) == text2.charAt(j-1)) {
                    memo[i][j] = 1 + memo[i - 1][j - 1];
                } else {
                    int top = memo[i - 1][j];
                    int left = memo[i][j - 1];
                    memo[i][j] = Math.max(top, left);
                }
            }
        }
        return memo[n][m];

    }

}
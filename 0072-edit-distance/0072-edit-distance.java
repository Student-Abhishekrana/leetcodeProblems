class Solution {

    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[][] max = new int[n + 1][m + 1];

        for (int i = 0; i < n + 1; i++) {
            for (int j = 0; j < m + 1; j++) {
                if (j == 0) {
                    max[i][j] = i;
                }
                if (i == 0) {
                    max[i][j] = j;
                }
            }
        }
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    max[i][j] = max[i - 1][j - 1];
                } else {

                    int insert = max[i][j - 1] + 1;
                    int delete = max[i - 1][j] + 1;
                    int replace = max[i - 1][j - 1] + 1;

                    max[i][j] = Math.min(insert, Math.min(delete, replace));
                }

            }
        }

        return max[n][m];
    }
}
class Solution {

    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();

        int[][] max = new int[n + 1][m + 1];

        for (int word1_iterator = 0; word1_iterator < n + 1; word1_iterator++) {

            max[word1_iterator][0] = word1_iterator;
        }

        for (int word2_iterator = 0; word2_iterator < m + 1; word2_iterator++) {

            max[0][word2_iterator] = word2_iterator;

        }

        for (int word1_iterator = 1; word1_iterator < n + 1; word1_iterator++) {
            for (int word2_iterator = 1; word2_iterator < m + 1; word2_iterator++) {

                if (word1.charAt(word1_iterator - 1) == word2.charAt(word2_iterator - 1)) {
                    max[word1_iterator][word2_iterator] = max[word1_iterator - 1][word2_iterator - 1];
                } else {

                    int insert = max[word1_iterator][word2_iterator - 1] + 1;
                    int delete = max[word1_iterator - 1][word2_iterator] + 1;
                    int replace = max[word1_iterator - 1][word2_iterator - 1] + 1;

                    max[word1_iterator][word2_iterator] = Math.min(insert,
                            Math.min(delete, replace));
                }

            }
        }

        return max[n][m];
    }
}
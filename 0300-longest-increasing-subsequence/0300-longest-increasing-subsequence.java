class Solution {
    public int lengthOfLIS(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int[] sortedArray = new int[set.size()];
        int index = 0;
        for (Integer elem : set) {
            sortedArray[index++] = elem;
        }

        Arrays.sort(sortedArray);

        //properties of longest common subsequences;
        int n = nums.length;
        int m = sortedArray.length;

        int[][] longest = new int[n + 1][m + 1];

        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < m + 1; j++) {
                if (nums[i - 1] == sortedArray[j - 1]) {
                    longest[i][j] = 1 + longest[i - 1][j - 1];
                } else {
                    longest[i][j] = Math.max(longest[i][j - 1], longest[i - 1][j]);
                }
            }
        }

        return longest[n][m];
    }
}
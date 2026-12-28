class Solution {
    public int lengthOfLIS(int[] nums) {

        int n = nums.length;
        int[] longest = new int[n];
        Arrays.fill(longest, 1);
        int max = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    longest[i] = Math.max(longest[i], longest[j] + 1);
                }
            }
            max = Math.max(max, longest[i]);
        }

        return max;
    }
}
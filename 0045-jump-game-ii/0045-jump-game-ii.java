class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        Arrays.fill(res, Integer.MAX_VALUE);
        res[0] = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j <= i + nums[i] && j < n; j++) {
                res[j] = Math.min(res[i] + 1, res[j]);
            }
        }
        return res[n - 1];

    }
}
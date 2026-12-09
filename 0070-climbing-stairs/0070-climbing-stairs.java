class Solution {
    public int climbStairs(int n) {
        //recursiion +memoiation
        int[] ans =new int[n+1];

        Arrays.fill(ans,-1);

        return countWays(n,ans);
    }

    private int countWays(int n,int[] ans){
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(ans[n] != -1){
            return ans[n];
        }
        ans[n] =countWays(n-1,ans)+countWays(n-2,ans);
        return ans[n];
    }
}
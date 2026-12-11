class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] memo =new int[amount+1];
        Arrays.fill(memo, -2);
      return  coinChangeUtil(coins,amount,memo);

       
    }

    private static int coinChangeUtil(int[] coins,int amount, int[] memo)
    {
        if(amount<0){
            return -1;
        }
        if(amount==0){
            return 0;
        }

        int minCount =Integer.MAX_VALUE;

        if(memo[amount] !=-2){
            return memo[amount];
        }

        for(int coin:coins){
            int res = coinChangeUtil(coins, amount-coin,memo);
           if(res >=0 && res<minCount){
            minCount=res+1;
           }

        }
           memo[amount] = minCount==Integer.MAX_VALUE?-1:minCount;

        return memo[amount] ;

    }
}
class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0) return 0;
        int n = coins.length;
        long [] dp = new long[amount+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0] = 0;

        for(int i = 0;i<n;i++){
            for(int j = 1;j<=amount;j++){
                long pick = Integer.MAX_VALUE;
                long skip = dp[j];

                if(j >= coins[i]) pick = 1 + dp[j - coins[i]];

                dp[j] = Math.min(pick,skip);
            }
        }
        
        return dp[amount] == Integer.MAX_VALUE ? -1 : (int)dp[amount];
    }
}
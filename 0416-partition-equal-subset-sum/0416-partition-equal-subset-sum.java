class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int total = 0;
        for(int num : nums) total += num;
        if(total % 2 != 0) return false;
        int target = total / 2;
        boolean [][] dp = new boolean[n+1][target+1];
        dp[0][0] = true;
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=target;j++){
                boolean pick = false;
                boolean skip = dp[i-1][j];
                if(j >= nums[i-1]) pick = dp[i-1][j-nums[i-1]];

                dp[i][j] = (skip || pick);
            }
        }

        return dp[n][target];
    }
}
class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            sum += nums[i];
        }

        Boolean[][] dp = new Boolean[n][sum+1];

        if(sum%2 != 0) return false;

        return solve(0, nums, sum/2, dp);
    }

    public boolean solve(int idx, int[] nums, int target, Boolean[][] dp){
        if(target == 0) return true;
        if(idx >= nums.length && target > 0) return false;
        if(idx >= nums.length || target < 0) return false;

        if(dp[idx][target] != null) return dp[idx][target];

        boolean op1 = solve(idx+1, nums, target, dp);
        boolean op2 = solve(idx+1, nums, target-nums[idx], dp);

        return dp[idx][target] = op1 || op2;
    }
}

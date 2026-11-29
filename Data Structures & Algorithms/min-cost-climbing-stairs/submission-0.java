class Solution {
    public int minCostClimbingStairs(int[] cost) {
        Integer[] dp = new Integer[cost.length+1];
        return Math.min(solve(0, cost, dp), solve(1, cost, dp));
    }

    public int solve(int idx, int[] cost, Integer[] dp){
        if(idx >= cost.length) return 0;

        if(dp[idx] != null) return dp[idx];

        int op1 = cost[idx] + solve(idx+1, cost, dp);
        int op2 = cost[idx] + solve(idx+2, cost, dp);

        return dp[idx] = Math.min(op1, op2);
    }
}

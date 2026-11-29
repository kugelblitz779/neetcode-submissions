class Solution {
    public int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        int op1 = solve(0, nums, nums.length-1, dp);

        Arrays.fill(dp, -1);
        int op2 = solve(1, nums, nums.length, dp);

        return Math.max(op1, op2);
    }

    public int solve(int idx, int[] nums, int end, int[] dp){
        if(idx >= end) return 0;

        if(dp[idx] != -1) return dp[idx];

        int op1 = nums[idx] + solve(idx+2, nums, end, dp);
        int op2 = solve(idx+1, nums, end, dp);

        return dp[idx] = Math.max(op1, op2);
    }
}

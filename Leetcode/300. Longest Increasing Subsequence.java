class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int [][] dp = new int[n][n+1];
        for(int [] row : dp){
            Arrays.fill(row,-1);
        }
        return solve(0,-1,nums,dp);
    }
    public int solve(int ind,int pre,int [] nums,int [][] dp){
        if(ind == nums.length) return 0;
        if(dp[ind][pre + 1] != -1) {
            return dp[ind][pre + 1];
        }
        int skip = solve(ind+1,pre,nums,dp);
        int take = 0;
        if(pre == -1||nums[ind]>nums[pre]){
            take = 1+solve(ind+1,ind,nums,dp);
        } 
        return dp[ind][pre+1] = Math.max(take,skip);
    }
}

//Leetcode Q.746

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);

       return  Math.min(helper(0,cost,dp),helper(1,cost,dp));
    }
    static int helper(int i,int[] cost,int[] dp){
        if(i>=cost.length) return 0;

        if(dp[i]!=-1){
            return dp[i];
        }
         int oneStep = helper(i + 1, cost,dp);
         int twoStep = helper(i + 2, cost,dp);

        return dp[i]= cost[i] + Math.min(oneStep,twoStep);


        



    }
}
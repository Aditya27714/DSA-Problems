//Leetcode Q.198

class Solution {
    public int rob(int[] nums) {
        int n=nums.length-1;
        int[] dp = new int[n+1];
        Arrays.fill(dp,-1);

      return helper(0,nums,dp);
    }
    static int helper(int i,int[] nums, int[] dp){
        if(i>=nums.length) return 0;
       
       if(dp[i]!=-1){
        return dp[i];
       }
       int select= nums[i] + helper(i+2,nums,dp);

       int skip= helper(i+1,nums,dp);

       return dp[i]=Math.max(select,skip);


    }
}
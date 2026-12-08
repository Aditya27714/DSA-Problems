//Leetcode Q.213

class Solution {
    public int rob(int[] nums) {
        int n=nums.length;

        int[] dp1 = new int[n+1];
        int[] dp2 = new int[n+1];

        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);

        if(n==1) return nums[0];

        return Math.max( helper(0,n-2,nums,dp1) ,helper(1,n-1, nums,dp2));
    }
    static int helper(int i,int end ,int[] nums, int[] dp){
        if(i>end) return 0;

        if(dp[i]!=-1){
            return dp[i];
        }

        int select =nums[i]+ helper(i+2,end,nums,dp);
        
        int skip=helper(i+1,end,nums,dp);

        return dp[i]=Math.max(select,skip);
    }
}
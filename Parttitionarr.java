//Leetcode Q.416

class Solution {
     public static Boolean[][] dp;
    public boolean canPartition(int[] nums) {
        int sum=0;
        int m=nums.length;
         for(int n : nums){
            sum+=n;
        }
        if(sum % 2!=0) return false;

        int target=sum/2; 

       dp = new Boolean[m][target+1];
         return helper(0,target,nums);     
    }
    static boolean helper(int i,int target,int[] nums){
        if(i==nums.length) return false;
        if(target==0) return true;

        if(dp[i][target]!=null){
            return dp[i][target];
        }
        
        boolean select=false;
        if(nums[i]<=target){
         select= helper(i+1,target-nums[i],nums);
    }
        boolean skip=helper(i+1,target,nums);

        return dp[i][target]= select || skip;

    }
}
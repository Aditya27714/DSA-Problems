//Leetcode Q.300

class Solution {
    public int lengthOfLIS(int[] nums) {
   int n = nums.length;
   int[][] dp = new int[n][n+1];
   for(int[] row : dp){
     Arrays.fill(row,-1);
   }
    return helper(0,-1,nums,dp);

    }
    static int helper(int index, int pre ,int[] nums,int[][] dp){
      if(index==nums.length) return 0;

      if(dp[index][pre+1]!=-1){
        return dp[index][pre+1];
      }
           
           int select =0;

           if(pre==-1 || nums[index]>nums[pre] ){
            select=1+helper(index+1,index,nums,dp);

           }

           int skip=helper(index+1,pre,nums,dp);
                  
          return dp[index][pre+1]= Math.max(select,skip);

          

       
    }
}
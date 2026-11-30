//Leetcode Q.174

class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int row =dungeon.length;
        int col=dungeon[0].length;

        int[][] dp = new int[row][col];

        for(int[] n : dp){
            Arrays.fill(n,-1);
        }
    

       return helper(0,0,row,col,dungeon,dp);
        
    }
    static int helper(int i,int j,int row ,int col ,int[][] dungeon,int[][]dp){

        if(i>=row || j>=col){
            return Integer.MAX_VALUE;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        if(i==row-1 && j==col-1){
            return dp[i][j]= Math.max(1,1-dungeon[i][j]);

        }

        int right = helper(i,j+1,row,col,dungeon,dp);
        int down = helper(i+1,j,row,col,dungeon,dp);

         int need= Math.min(right,down);
        
      return   dp[i][j]=Math.max(1,need-dungeon[i][j]);

        

     


    }
}
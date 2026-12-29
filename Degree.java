//Leetcode Q.3898

class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n =matrix.length;
        
        int[] ans = new int[n];

        for(int i=0;i<n;i++){
            for( int val: matrix[i]){
                ans[i]+= val;
            }
        }
        return ans;
    }
}
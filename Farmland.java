//Leetcode Q.1992

class Solution {
    int lastrow,lastcol;
    public int[][] findFarmland(int[][] land) {
        List<int[]> list = new ArrayList<>();

        int n= land.length;
        int m= land[0].length;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1){
                    lastrow=i;
                    lastcol=j;

                    dfs(land,i,j);

                     list.add(new int[]{i, j, lastrow, lastcol});
                }
            }
        }
        return list.toArray(new int[list.size()][]);
    }

    public void  dfs(int[][] land , int i , int j){
        int n= land.length;
        int m= land[0].length;

        if(i<0 || j<0 || i>=n || j>=m || land[i][j]==0){
            return ;
        }

         land[i][j]=0;

         lastrow=Math.max(lastrow,i);
         lastcol=Math.max(lastcol,j);

          dfs(land,i+1,j);
          dfs(land,i-1,j);
          dfs(land,i,j+1);
          dfs(land,i,j-1);
    }
}
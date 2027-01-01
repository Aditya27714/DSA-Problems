//Leetcode Q.130



class Solution {
    public void solve(char[][] board) {
        int n=board.length;
        int m=board[0].length;

        boolean[][] Visited = new boolean[n][m];

        for(int i=0;i<n;i++){
            if(board[i][0]=='O'&& !Visited[i][0]){
                dfs(board,Visited,i,0);
            }
            if(board[i][m-1]=='O'&& !Visited[i][m - 1]){
                dfs(board,Visited,i,m-1);
            }
        }

        for(int j=0;j<m;j++){
            if(board[0][j]=='O'&& !Visited[0][j]){
                dfs(board,Visited,0,j);
            }
            if(board[n-1][j]=='O' && !Visited[n - 1][j]){
                dfs(board,Visited,n-1,j);
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='O' && !Visited[i][j]){
                    board[i][j]='X';
                }
            }
        }

        }
    
    public void dfs(char[][] board , boolean[][] Visited,int i ,int j){
        int n=board.length;
        int m=board[0].length;

        if(i<0 || j<0 || i>=n || j>=m || board[i][j]=='X' || Visited[i][j]){
            return;
        }

       Visited[i][j]=true;

        dfs(board,Visited,i+1,j);
        dfs(board,Visited,i-1,j);
        dfs(board,Visited,i,j+1);
        dfs(board,Visited,i,j-1);
        
    }
}
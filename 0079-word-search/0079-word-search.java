class Solution {
    int n , m;
    int [] dr = {0,0,1,-1};
    int [] dc = {1,-1,0,0};
    char [][] board;
    String word;
    public boolean dfs(int i,int j,int a,boolean [][] vis){
        vis[i][j] = true;
        if(a == word.length() - 1) return true;
        for(int k = 0;k<4;k++){
            int ni = i + dr[k];
            int nj = j + dc[k];
            if(Math.min(ni,nj) >= 0 && ni < n && nj < m &&
            !vis[ni][nj] && word.charAt(a+1) == board[ni][nj]){
                if(dfs(ni,nj,a+1,vis)) return true;
            }
        }
        vis[i][j] = false;
        return false;
    }
    public boolean exist(char[][] board, String word) {
        n = board.length;
        m = board[0].length;
        this.word = word;
        this.board = board;

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(board[i][j] == word.charAt(0) && dfs(i,j,0,new boolean[n][m])){
                    return true;
                }
            }
        }
        return false;
    }
}
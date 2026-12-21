class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        int fresh_oranges = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i,j});
                }
                if(grid[i][j] == 1) fresh_oranges++;
            }
        }
        if(q.isEmpty() && fresh_oranges == 0) return 0;
        int [] dr = {0,0,-1,1};
        int [] dc = {1,-1,0,0};
        int min_minutes = 0;

        while(!q.isEmpty()){
            int size = q.size();
            for(int k = 0;k<size;k++){
                int [] top = q.poll();
                int x = top[0];
                int y = top[1]; 

                for(int i = 0;i<4;i++){
                    int nx = dr[i] + x;
                    int ny = dc[i] + y;

                    if(Math.min(nx,ny) >= 0 && nx < n && ny < m && grid[nx][ny] == 1){
                        q.add(new int[]{nx,ny});
                        grid[nx][ny] = 2;
                        fresh_oranges--;
                    }
                }
            }
            min_minutes++;
        }

        if(fresh_oranges > 0) return -1;
        return min_minutes-1;
    }
}
class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;

        int [] Degree = new int[n+1];

        for(int [] edge : edges){
            int u = edge[0];
            int v = edge[1];
            Degree[u]++;
            Degree[v]++;

            if(Degree[u] == n-1) return u;
            if(Degree[v] == n-1) return v; 
        }

        return -1;
    }
}
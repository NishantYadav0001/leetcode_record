class Solution {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if(n == 1) return List.of(0);
        List<List<Integer>> adjList = new ArrayList<>();
        int[] inDegree = new int[n];

        for (int i = 0; i < n; i++) {
            adjList.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            inDegree[u]++;
            inDegree[v]++;

            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }

        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 1)
                q.add(i);
        }

        int remaining_node = n;

        while (remaining_node > 2) {
            int q_size = q.size();
            remaining_node -= q_size;

            for(int i = 0;i<q_size;i++){
                int u = q.poll();
                for(int v : adjList.get(u)){
                    inDegree[v]--;
                    if(inDegree[v] == 1){
                        q.add(v);
                    }
                }
            }
        }
        List<Integer> result = new ArrayList<>(q);
        return result;
    }
}
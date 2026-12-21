class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int n = prerequisites.length;
        List<List<Integer>> adjList = new ArrayList<>();
        int[] inOrder = new int[numCourses];


        for(int i = 0;i<numCourses;i++) adjList.add(new ArrayList<>());
        for(int i = 0;i<n;i++){
            int u = prerequisites[i][0];
            int v = prerequisites[i][1];

            adjList.get(v).add(u);
            inOrder[u]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for(int i = 0;i<numCourses;i++){
            if(inOrder[i] == 0){
                q.add(i);
            }
        }
        if(q.isEmpty()) return new int[]{};
        int[] result = new int[numCourses];
        int i = 0;
        while(!q.isEmpty()){
            int u = q.poll();
            result[i++] = u;
            for(int v : adjList.get(u)){
                inOrder[v]--;
                if(inOrder[v] == 0){
                    q.add(v);
                }
            }
        }
        if(i < numCourses) return new int[]{};
        return result;
    }
}
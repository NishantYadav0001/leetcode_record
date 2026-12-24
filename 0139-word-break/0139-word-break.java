class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        HashSet<String> words = new HashSet<>(wordDict);
        Queue<Integer> queue = new ArrayDeque<>();
        boolean [] visited = new boolean[n+1];
        queue.add(0);

        while(!queue.isEmpty()){
            int start = queue.poll();
            if(start == n) return true;
            for(int end = start+1;end<=n;end++){
                if(visited[end]) continue;

                if(words.contains(s.substring(start,end))){
                    queue.add(end);
                    visited[end] = true;
                }
            }
        }

        return false;
    }
}
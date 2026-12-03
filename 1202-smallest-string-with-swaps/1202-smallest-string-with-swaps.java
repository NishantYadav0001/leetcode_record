class Solution {

    int [] parent;
    int [] size;

    public int find(int u){
        if(parent[u] == u) return u;
        return parent[u] = find(parent[u]);
    }

    public void union(int u,int v){
        int pu = find(u);
        int pv = find(v);

        if(pu == pv) return;
        if(size[pu] < size[pv]){
            parent[pu] = pv;
            size[pv] += size[pu];
        }
        else{
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int len = s.length();

        if(len == 0) return s;

        size = new int[len];
        parent = new int[len];
        List<List<Integer>> list = new ArrayList<>();
        List<List<Character>> ch = new ArrayList<>();

        for(int i = 0;i<len;i++){
            parent[i] = i;
            size[i] = 1;
            list.add(new ArrayList<>());
            ch.add(new ArrayList<>());
        }

        for(List<Integer> p : pairs){
            int u = p.get(0);
            int v = p.get(1);

            union(u,v);
        }

        for(int i = 0;i<len;i++){
            int p = find(i);
            list.get(p).add(i);
            ch.get(p).add(s.charAt(i));
        }

        char [] ans = new char[len];
        for(int i = 0;i<list.size();i++){
            List<Integer> temp = list.get(i);
            List<Character> tempCh = ch.get(i);

            Collections.sort(temp);
            Collections.sort(tempCh);
            
            for(int j = 0;j<tempCh.size();j++){
                ans[temp.get(j)] = tempCh.get(j);
            }
        }

        String result = new String(ans);
        return result;
    }
}
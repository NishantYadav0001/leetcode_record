class Solution {
    public String reorganizeString(String s) {
        int n = s.length();

        int[] freq = new int[26];
        int max_freq = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            freq[ch]++;

            max_freq = Math.max(max_freq, freq[ch]);
        }

        if(max_freq > (n + 1) / 2) return "";

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if (a[0] != b[0])
                return b[0] - a[0];
            return b[1] - a[1];
        });

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.add(new int[]{freq[i],i});
            }

        }

        StringBuilder result = new StringBuilder();
        int[] prev = null;
        while (!pq.isEmpty()) {
            int [] curr = pq.poll();
            result.append((char)('a' + curr[1]));

           curr[0]--;
            if(prev != null && prev[0] > 0){
                pq.add(prev);
            }
            prev = curr;
        }
        return result.toString();
    }
}
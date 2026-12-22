class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));

        List<List<Integer>> temp = new ArrayList<>();

        for(int i = 0;i<n;i++){
            int j = i+1;
            int start = intervals[i][0];
            int end = intervals[i][1];

            while(j < n && intervals[j][0] <= end){
                end = Math.max(end,intervals[j][1]);
                j++;
            }
            temp.add(Arrays.asList(start, end));
            i = j-1;
        }

        int[][] result = new int[temp.size()][2];
        int i = 0;
        for(List<Integer> t : temp){
            result[i][0] = t.get(0);
            result[i][1] = t.get(1);
            i++;
        }
        return result;
    }
}
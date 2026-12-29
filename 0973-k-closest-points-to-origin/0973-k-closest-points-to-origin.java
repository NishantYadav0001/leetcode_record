class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int n = points.length;
        PriorityQueue<double[]> pq = new PriorityQueue<>((a,b) -> Double.compare(b[0],a[0]));

        for(int [] point : points){
            long disX = Math.abs(point[0] - 0);
            long disY = Math.abs(point[1] - 0);
            double final_dis = (double)Math.sqrt((disX*disX) + (disY * disY));
            pq.add(new double[]{final_dis , point[0],point[1]});
            if(pq.size() > k) pq.remove();
        }

        int[][] result = new int[k][2];

        for(int i = k-1;i>=0;i--){
            double [] top = pq.remove();

            result[i][0] = (int)top[1];
            result[i][1] = (int)top[2];
        }

        return result;
    }
}
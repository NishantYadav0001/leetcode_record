class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;

        HashMap<Integer,Integer> index = new HashMap<>();

        for(int i = 0;i<n;i++){
            index.put(nums[i],i);
        }

        for(int [] op : operations){
            int original = op[0];
            int replacement = op[1];

            int idx = index.get(original);
            nums[idx] = replacement;
            index.remove(original);
            index.put(replacement,idx);
        }

        return nums;
    }
}
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        
        int [] prefixLength = new int[n];
        int [] suffixLength = new int[n];

        Arrays.fill(prefixLength,1);
        Arrays.fill(suffixLength,1);
        int maxPrefix = 1;
        int maxSuffix = 1;

        for(int i = 1;i<n;i++){
            if(nums[i] >= nums[i-1]){
                prefixLength[i] += prefixLength[i-1];
            }

            maxPrefix = Math.max(maxPrefix,prefixLength[i]);
        }

        for(int i = n-2;i>=0;i--){
            if(nums[i+1] >= nums[i]){
                suffixLength[i] += suffixLength[i+1];
            }

            maxSuffix = Math.max(maxSuffix,suffixLength[i]);
        }


        int result = Math.max(maxSuffix,maxPrefix);

        for(int i = 0;i<n;i++){
            if(i > 0 && i < n-1 && nums[i-1] <= nums[i+1]){
                result = Math.max(result,prefixLength[i-1] + suffixLength[i+1] + 1);
            }
            if(i > 0 && nums[i] < nums[i-1]){
                result = Math.max(result,prefixLength[i-1] + 1);
            }
            if(i < n-1 && nums[i+1] < nums[i]){
                result = Math.max(result,suffixLength[i+1] + 1);
            }
        }
        return result;
    }
}
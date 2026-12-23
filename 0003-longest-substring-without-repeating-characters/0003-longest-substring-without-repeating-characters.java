class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();

        int left = 0;
        int [] freq = new int[256];
        int longest_length = 0;

        for(int right = 0;right<n;right++){
            int ch = s.charAt(right);
            freq[ch]++;

            while(left < n && freq[ch] > 1){
                freq[s.charAt(left)]--;
                left++;
            }

            longest_length = Math.max(longest_length,right-left+1);
        }

        return longest_length;
    }
}
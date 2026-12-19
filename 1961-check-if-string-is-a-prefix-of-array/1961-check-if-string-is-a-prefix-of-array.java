class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int len = words.length;

        int j = 0;
        for(int i = 0;i<len && j < n;i++){
            String temp = words[i];
            if(n-j < temp.length()) return false;
            if(j + temp.length() > n || !s.substring(j,j + temp.length()).equals(temp)) return false;

            j += temp.length();
        }
        if(j < n) return false;
        return true;
    }
}
class Solution {
    public String replaceDigits(String s) {
        int len = s.length();

        StringBuilder result = new StringBuilder();

        for(int i = 1;i<len;i+=2){
            char ch = s.charAt(i-1);
            int digit = s.charAt(i) - '0';

            result.append(ch).append((char) (ch + digit));
        }
        if(len % 2 != 0) result.append(s.charAt(len-1));
        return result.toString();
    }
}
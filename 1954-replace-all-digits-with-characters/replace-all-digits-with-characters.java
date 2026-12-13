class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        sb.append(s.charAt(0));
        for (int i = 1; i < s.length(); i++) {
            int num = s.charAt(i)-'0';
            char ch = s.charAt(i-1);
            ch = (char)(ch + num);
            sb.append(ch);
            i++;

            if (s.length() > i) sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
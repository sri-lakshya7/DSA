class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder(words[0]);
        int i = 1;
        while((i < words.length) && (s.length() > sb.length())) {
            sb.append(words[i++]);
        }
        
        // System.out.print(s + "\n" + sb);
        return s.equals(sb.toString());
    }
}
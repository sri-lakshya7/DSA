class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        StringBuilder sb = new StringBuilder();
        sb.append(strs[0]);

        for (String str: strs) {
            if (str.length() == 0 || sb.isEmpty()) return "";
            System.out.println("Hey");
            findPrefix(sb, str);
        }

        return sb.toString();
    }

    private void findPrefix(StringBuilder sb, String str) {
        int n = Math.min(sb.length(), str.length()), i = 0;

        for (; i < n; i++) {
            if (sb.charAt(i) == str.charAt(i)) continue;
            break;
        }

        sb.setLength(i);
    }
}
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0, len = 0;

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                if (idx == s.length()) return false;

                char ch1 = s.charAt(idx++);
                char ch2 = words[i].charAt(j);

                if (ch1 != ch2) return false;
                
            }
            len += words[i].length();
            if (idx == s.length()) return true;
        }
        
        // System.out.print("Len: " + len + "\nS.length(): " + s.length());
        return false;
    }
}
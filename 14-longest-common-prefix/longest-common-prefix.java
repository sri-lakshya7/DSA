class Solution {
    private class Trie{
        Trie[] trie;
        int wordCount;
        
        Trie(){
            trie = new Trie[26];
            wordCount = 0;
        }
    }

    private Trie root = new Trie();

    public String longestCommonPrefix(String[] strs) {
        for (String str: strs) {
            addWord(str);
        }
        return findPrefix(strs.length).toString();
    }

    private void addWord(String str){
        Trie temp = root;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (temp.trie[ch - 'a'] == null) temp.trie[ch - 'a'] = new Trie();
            temp.wordCount++;
            temp = temp.trie[ch - 'a'];
        }
    }

    private StringBuilder findPrefix(int size) {
        Trie temp = root;
        StringBuilder sb = new StringBuilder();

        while(true) {
            int idx = iterate(temp, size);
            if (idx == -1) break;

            char ch = (char)('a' + idx);
            sb.append(ch);
            temp = temp.trie[idx];
        }

        return sb;
    }

    private int iterate(Trie temp, int size) {
        int count = 0, idx = -1;
        for (int i = 0; i < 26; i++) {
            if (temp.trie[i] != null && temp.wordCount == size) {
                count++;
                idx = i;
            }
        }
        
        if (count == 1) return idx;
        return -1;
    }
}
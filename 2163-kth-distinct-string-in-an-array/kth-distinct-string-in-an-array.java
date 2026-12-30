class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> repSet = new HashSet<>();
        HashSet<String> disSet = new HashSet<>();

        for (String str: arr) {
            if (disSet.contains(str)) {
                disSet.remove(str);
                repSet.add(str);
            } else if (repSet.contains(str)) {
                continue;
            } else {
                disSet.add(str);
            }
        }

        int i = 0;
        for (String str: arr) {
            if (disSet.contains(str)) {
                i++;
                if (i == k) return str;
            }
        }
        return "";
    }
}
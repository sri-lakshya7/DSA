class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> set = new HashSet<>();
        for (int bulb: bulbs) {
            if (!set.add(bulb)) set.remove(bulb);
        }

        List<Integer> lst = new ArrayList<>(set);
        Collections.sort(lst);

        return lst;
    }
}
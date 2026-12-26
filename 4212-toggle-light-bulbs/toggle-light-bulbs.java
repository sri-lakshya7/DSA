class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] map = new boolean[101];

        for (int bulb: bulbs)
            map[bulb] = !map[bulb];

        List<Integer> lst = new ArrayList<>();
        for (int i = 1; i <= 100; i++)
            if(map[i]) lst.add(i);
        
        return lst;
    }
}
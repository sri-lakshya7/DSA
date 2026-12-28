class Solution {
    public int minLights(int[] lights) {
        int lim = -1;
        for (int i = 0; i < lights.length; i++) {
            if (lights[i] > 0) lim = Math.max(lim, i + lights[i]);
            else if (i <= lim) lights[i] = -1;
        }

        lim = lights.length;
        for (int i = lights.length-1; i >= 0; i--) {
            if (lights[i] > 0) lim = Math.min(lim, i - lights[i]);
            else if (i >= lim) lights[i] = -1;
        }

        lim = 0;
        for (int i = 0; i < lights.length; i++) {
            if (lights[i] == 0) {
                lim++;
                // System.out.print(i + " ");
                i += 2;
            }
        }

        return lim;
    }
}
class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> lst = new ArrayList<>();
        for (int i=0; i<land.length; i++) {
            for(int j=0; j<land[i].length; j++) {
                if (land[i][j] == 1)
                mark(land, lst, i, j);
            }
        }
        int[][] arr = new int[lst.size()][];
        for (int i=0; i<arr.length; i++) {
            arr[i] = lst.get(i);
        }

        return arr;
    }

    private void mark(int[][] land, List<int[]> lst, int i, int j) {
        int r = i, c = j;
        while (c+1 < land[0].length && land[r][c+1] == 1) c++;
        while (r+1 < land.length && land[r+1][c] == 1) r++;

        lst.add(new int[]{i,j,r,c});

        for (int a = i; a <= r; a++) {
            for (int b = j; b <= c; b++) {
                land[a][b] = 2;
            }
        }
    }
}
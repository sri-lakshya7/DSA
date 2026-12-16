class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> lst = new ArrayList<>();
        for (int i=0; i<land.length; i++) {
            for(int j=0; j<land[i].length; j++) {
                if (land[i][j] == 1)
                bfs(land, lst, i, j);
            }
        }
        int[][] arr = new int[lst.size()][];
        for (int i=0; i<arr.length; i++) {
            arr[i] = lst.get(i);
        }

        return arr;
    }

    private void bfs(int[][] land, List<int[]> lst, int i, int j) {
        int[] arr = new int[4];
        arr[0] = i; arr[1] = j;
        Queue<Integer> q = new ArrayDeque<>();
        land[i][j] = 2;
        q.offer(i);
        q.offer(j);

        while(!q.isEmpty()) {
            int r = q.poll(); 
            int c = q.poll();

            // land[r][c] = 2;
            i = r; j = c;
            
            if(r+1 < land.length && land[r+1][c] == 1) {
                land[r+1][c] = 2;
                q.offer(r+1);
                q.offer(c);
            }

            if (c+1 < land[0].length && land[r][c+1] == 1) {
                land[r][c+1] = 2;
                q.offer(r);
                q.offer(c+1);
            }
        }

        arr[2] = i;
        arr[3] = j;
        lst.add(arr);
    }
}
class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1') {
                    // bfs(i, j, grid);
                    dfs(i, j, grid);
                    count++;
                }
            }
        }

        return count;
    }

    private void dfs(int i, int j, char[][] grid) {
        if (i < 0 || j < 0 || i >= grid.length || j >= grid[i].length) return;
        if (grid[i][j] != '1') return;

        grid[i][j] = '2';

        dfs(i+1, j, grid);
        dfs(i, j+1, grid);
        dfs(i, j-1, grid);
        dfs(i-1, j, grid);
    }

    private void bfs(int i, int j, char[][] grid) {
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{i,j});
        grid[i][j] = '2';

        while(!q.isEmpty()) {
            int[] arr = q.poll();

            if (validate(arr[0]+1, arr[1], grid))
                q.offer(new int[]{arr[0]+1, arr[1]});

            if (validate(arr[0], arr[1]+1, grid))
                q.offer(new int[]{arr[0], arr[1]+1});

            if (validate(arr[0]-1, arr[1], grid))
                q.offer(new int[]{arr[0]-1, arr[1]});

            if (validate(arr[0], arr[1]-1, grid))
                q.offer(new int[]{arr[0], arr[1]-1});
        }
    }

    private boolean validate(int i, int j, char[][] grid) {
        if (i < 0 || j < 0) return false;
        if (i == grid.length || j == grid[i].length) return false;
        if (grid[i][j] != '1') return false;
        grid[i][j] = '2';
        return true;
    }
}
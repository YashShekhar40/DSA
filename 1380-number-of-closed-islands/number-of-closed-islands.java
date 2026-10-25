class Solution {
    public int closedIsland(int[][] grid) 
    {
        boolean[][] vis = new boolean[grid.length][grid[0].length];
        int count = 0;

        for (int i = 0; i < grid.length; ++i)
        {
            for (int j = 0; j < grid[0].length; ++j)
            {
                if (grid[i][j] == 0 && !vis[i][j] && dfs(i, j, grid.length, grid[0].length, grid, vis))
                {
                    ++count;
                }
            }
        }

        return count;
    }

    public boolean dfs (int i, int j, int x, int y, int[][] grid, boolean[][] vis)
    {
        if (i < 0 || i >= x || j < 0 || j >= y)
        {
            return false;
        }

        if (grid[i][j] == 1 || vis[i][j])
        {
            return true;
        }

        vis[i][j] = true;
        boolean isClosed = true;
        int[] diri = {0, 1, 0, -1};
        int[] dirj = {-1, 0, 1, 0};

        for (int m = 0; m < 4; ++m)
        {
            int r = i + diri[m];
            int c = j + dirj[m];

            if (!dfs(r, c, x, y, grid, vis))
            {
                isClosed = false;
            }
        }

        return isClosed;
    }
}
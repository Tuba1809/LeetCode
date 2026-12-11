class Solution {
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {

        int[][] grid = new int[m][n];

        // Mark guards
        for (int[] guard : guards) {
            grid[guard[0]][guard[1]] = 1;
        }

        // Mark walls
        for (int[] wall : walls) {
            grid[wall[0]][wall[1]] = 2;
        }

        // Four directions: up, down, left, right
        int[][] directions = {
            {-1, 0},
            {1, 0},
            {0, -1},
            {0, 1}
        };

        // Traverse from every guard
        for (int[] guard : guards) {

            for (int[] dir : directions) {

                int r = guard[0] + dir[0];
                int c = guard[1] + dir[1];

                while (r >= 0 && r < m && c >= 0 && c < n) {

                    // Stop if we encounter a wall or another guard
                    if (grid[r][c] == 1 || grid[r][c] == 2) {
                        break;
                    }

                    // Mark cell as guarded
                    grid[r][c] = 3;

                    r += dir[0];
                    c += dir[1];
                }
            }
        }

        // Count unoccupied and unguarded cells
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}

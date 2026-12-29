class Solution {
    public int uniquePaths(int[][] grid) {
        final int MOD = 1_000_000_007;
        int n = grid[0].length;
        int[] down = new int[n];
        for (int i = 0; i < grid.length; i++) {
            int right = (i == 0) ? 1 : 0;

            for (int j = 0; j < n; j++) {
                int a = right, b = down[j];

                if (grid[i][j] == 0) {
                    int total = (a + b) % MOD;
                    right = total;
                    down[j] = total;
                } else {
                    right = b;
                    down[j] = a;
                }
            }
        }
        return down[n - 1];
    }
}
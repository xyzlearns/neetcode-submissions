class Solution {
        public int numIslands(char[][] grid) {
                int m = grid.length;
                        int n = grid[0].length;
                                int count = 0;

                                        for (int i = 0; i < m; i++) {
                                                    for (int j = 0; j < n; j++) {
                                                                    if (grid[i][j] == '1') {
                                                                                        count++;
                                                                                                            dfs(grid, i, j);
                                                                                                                            }
                                                                                                                                        }
                                                                                                                                                }

                                                                                                                                                        return count;
                                                                                                                                                            }

                                                                                                                                                                private void dfs(char[][] grid, int row, int col) {
                                                                                                                                                                        int m = grid.length;
                                                                                                                                                                                int n = grid[0].length;

                                                                                                                                                                                        // Out of bounds or water
                                                                                                                                                                                                if (row < 0 || row >= m || col < 0 || col >= n || grid[row][col] == '0') {
                                                                                                                                                                                                            return;
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                            // Mark as visited
                                                                                                                                                                                                                                    grid[row][col] = '0';

                                                                                                                                                                                                                                            // Explore 4 directions
                                                                                                                                                                                                                                                    dfs(grid, row + 1, col);
                                                                                                                                                                                                                                                            dfs(grid, row - 1, col);
                                                                                                                                                                                                                                                                    dfs(grid, row, col + 1);
                                                                                                                                                                                                                                                                            dfs(grid, row, col - 1);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                }

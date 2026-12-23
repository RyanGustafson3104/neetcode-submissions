class Solution {
    private static final int[][] directions = {{0,-1},{-1,0},{0,1},{1,0}};
    public int numIslands(char[][] grid) {
        int islands = 0;
        final int ROWS = grid.length;
        final int COLS = grid[0].length;

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == '1'){
                    bfs(grid, r, c, ROWS, COLS);
                    islands++;
                }
            }
        }

        return islands;

    }

    private void bfs(char[][] grid, int row, int col, final int ROWS, final int COLS){
        ArrayDeque<Integer[]> q = new ArrayDeque<>();
        q.offer(new Integer[]{row,col});
        grid[row][col] = '0';

        while(!q.isEmpty()){
            Integer[] temp = q.poll();
            int r = temp[0];
            int c = temp[1];
            

            for(int[] dir : directions){
                int nr = r + dir[0];
                int nc = c + dir[1];

                if(nr >= 0 &&
                    nr < ROWS &&
                    nc >= 0 &&
                    nc < COLS &&
                    grid[nr][nc] == '1'){
                        q.offer(new Integer[]{nr,nc});
                        grid[nr][nc] = '0';
                    }
            }
        }
    }
}

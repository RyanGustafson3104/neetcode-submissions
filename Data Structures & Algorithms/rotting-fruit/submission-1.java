class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayDeque<Integer[]> q = new ArrayDeque<>();
        int fresh = 0;
        int minutes = 0;
        final int ROWS = grid.length;
        final int COLS = grid[0].length;

        for(int r = 0; r < ROWS; r++){
            for(int c = 0; c < COLS; c++){
                if(grid[r][c] == 1)
                    fresh++;
                else if(grid[r][c] == 2){
                    q.offer(new Integer[]{r,c});
                }
            }
        }
        final int[][] directions = {{0,-1},{-1,0},{0,1},{1,0}};
        while(fresh > 0 && !q.isEmpty()){
            final int size = q.size();

            for(int i = 0; i < size; i++){
                Integer[] temp = q.poll();
                
                for(int[] dir : directions){
                    final int nr = temp[0] + dir[0];
                    final int nc = temp[1] + dir[1];

                    if(nr >= 0 && nr < ROWS && nc >= 0 && nc < COLS && grid[nr][nc] == 1){
                        q.offer(new Integer[]{nr,nc});
                        grid[nr][nc] = 2;
                        fresh--;
                    }
                }
            }



            minutes++;
        }
        
        return (fresh == 0) ? minutes : -1;
        
    }
}

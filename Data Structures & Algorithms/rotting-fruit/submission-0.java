class Solution {
    public int orangesRotting(int[][] grid) {
        ArrayDeque<Integer[]> q = new ArrayDeque<>();

        int fresh = 0;
        int time = 0;

        final int ROWS = grid.length;
        final int COLS = grid[0].length;

        for(int i = 0; i < ROWS; i++){
            for(int j = 0; j < COLS; j++){
                if(grid[i][j] == 1)
                    fresh++;
                if(grid[i][j] == 2)
                    q.offer(new Integer[]{i,j});
            }
        }

        int[][] dir = {{0,-1},{-1,0},{0,1},{1,0}};

        while(fresh > 0 && !q.isEmpty()){
            int length = q.size();
            for(int i = 0; i < length; i++){
                int r = q.peek()[0];
                int c = q.peek()[1];
                q.poll();

                for(int[] subDir : dir){
                    int dr = r + subDir[0];
                    int dc = c + subDir[1];
                    
                    if(dr >= 0 && dr < ROWS && dc >= 0 && dc < COLS && grid[dr][dc] == 1){
                        q.offer(new Integer[]{dr, dc});
                        grid[dr][dc] = 2;
                        fresh--;
                    }
                }
            }

            time++;
                
        }

        return (fresh == 0) ? time : -1;
    }
}

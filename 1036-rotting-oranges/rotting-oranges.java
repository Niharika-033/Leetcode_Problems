
class Solution {
    public static void bfs(int[][] grid,int[] fresh,int[] time){
        Queue<int[]>q=new LinkedList<>();

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
            }
        }

        while(!q.isEmpty() && fresh[0]>0){
            int size=q.size();

            for(int i=0;i<size;i++){
                int curr[]=q.remove();
                int r=curr[0];
                int c=curr[1];

                if(r-1>=0 && grid[r-1][c]==1){
                    fresh[0]--;
                    grid[r-1][c]=2;
                    q.add(new int[]{r-1,c});
                }
                if(r+1<grid.length && grid[r+1][c]==1){
                    fresh[0]--;
                    grid[r+1][c]=2;
                    q.add(new int[]{r+1,c});
                }
                if(c-1>=0 && grid[r][c-1]==1){
                    fresh[0]--;
                    grid[r][c-1]=2;
                    q.add(new int[]{r,c-1});
                }
                if(c+1<grid[0].length && grid[r][c+1]==1){
                    fresh[0]--;
                    grid[r][c+1]=2;
                    q.add(new int[]{r,c+1});
                }
            }
            time[0]++;
        }
    }

    public int orangesRotting(int[][] grid) {
        int[] fresh={0};
        int[] time={0};

        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    fresh[0]++;
                }
            }
        }

        bfs(grid,fresh,time);

        if(fresh[0]>0){
            return -1;
        }
        else{
            return time[0];
        }
    }
}

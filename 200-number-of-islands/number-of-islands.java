class Solution {
    public void bfs(char grid[][],boolean vis[][],int i,int j){
        Queue<int[]>q=new LinkedList<>();
        q.add(new int[]{i,j});
        vis[i][j]=true;
        while(!q.isEmpty()){
            int[] curr=q.remove();
            int r=curr[0];
            int c=curr[1];
            if(r-1>=0 && grid[r-1][c]=='1' && !vis[r-1][c]){
                q.add(new int[]{r-1,c});
                vis[r-1][c]=true;
            }
            if(r+1<grid.length && grid[r+1][c]=='1' && !vis[r+1][c]){
                q.add(new int[]{r+1,c});
                vis[r+1][c]=true;
            }
            if(c-1>=0 && grid[r][c-1]=='1' && !vis[r][c-1]){
                q.add(new int[]{r,c-1});
                vis[r][c-1]=true;
            }
            if(c+1<grid[0].length && grid[r][c+1]=='1' && !vis[r][c+1]){
                q.add(new int[]{r,c+1});
                vis[r][c+1]=true;
            }

        }
    }
public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int count=0;
        boolean vis[][]=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!vis[i][j] && grid[i][j]=='1'){
                    bfs(grid,vis,i,j);
                    count++;
                }
            }
        }
        return count;
       
    }
}
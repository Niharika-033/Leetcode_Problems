
class Solution{
    int count=0;
    public boolean dfs(int[][] grid1,int i,int j,int[][] grid2){
        if(i<0||i>=grid2.length||j<0||j>=grid2[0].length||grid2[i][j]==0){
            return true;
        }
        grid2[i][j]=0;
        boolean ans=true;
        if(grid1[i][j]==0){
            ans=false;
        }
        boolean down=dfs(grid1,i+1,j,grid2);
        boolean right=dfs(grid1,i,j+1,grid2);
        boolean left=dfs(grid1,i,j-1,grid2);
        boolean up=dfs(grid1,i-1,j,grid2);
        return ans&&down&&right&&left&&up;
    }
    public int countSubIslands(int[][] grid1,int[][] grid2){
        count=0;
        for(int i=0;i<grid2.length;i++){
            for(int j=0;j<grid2[0].length;j++){
                if(grid2[i][j]==1){
                    if(dfs(grid1,i,j,grid2)){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}

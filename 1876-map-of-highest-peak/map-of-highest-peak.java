class Solution {
    public int[][] highestPeak(int[][] isWater) {
        Queue<int[]>q=new LinkedList<>();
        boolean visited[][]=new boolean[isWater.length][isWater[0].length];
        for(int i=0;i<isWater.length;i++){
            for(int j=0;j<isWater[0].length;j++){
                if(isWater[i][j]==1){
                    isWater[i][j]=0;
                    visited[i][j]=true;
                    q.add(new int[]{i,j});
                }
            }
        }
        while(!q.isEmpty()){
            int curr[]=q.remove();
            int r=curr[0];
            int c=curr[1];

            if(r-1>=0 && !visited[r-1][c]){
                isWater[r-1][c]=isWater[r][c]+1;
                visited[r-1][c]=true;
                q.add(new int[]{r-1,c});
            }
            if(r+1<isWater.length && !visited[r+1][c]){
                isWater[r+1][c]=isWater[r][c]+1;
                visited[r+1][c]=true;
                q.add(new int[]{r+1,c});
            }
            if(c-1>=0 && !visited[r][c-1]){
                isWater[r][c-1]=isWater[r][c]+1;
                visited[r][c-1]=true;
                q.add(new int[]{r,c-1});
            }
            if(c+1<isWater[0].length && !visited[r][c+1]){
                isWater[r][c+1]=isWater[r][c]+1;
                visited[r][c+1]=true;
                q.add(new int[]{r,c+1});
            }
        }
        return isWater;
    }
}
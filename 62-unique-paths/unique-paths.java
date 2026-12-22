class Solution {
    int dp[][];
    public int paths(int m,int n,int dp[][],int i,int j){
          if(i==m-1 && j==n-1){
            return 1;
        }
        if(i>=m || j>=n){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int side=paths(m,n,dp,i+1,j);
        int down=paths(m,n,dp,i,j+1);
        return dp[i][j]= side+down;
    }
    public int uniquePaths(int m, int n) {
        dp=new int[m][n];
        for(int arr[] : dp)
        Arrays.fill(arr,-1);
        return paths(m,n,dp,0,0);

    }
}
class Solution {
    public int find(String a,String b,int i,int j,int dp[][]){
        int m=a.length();
        int n=b.length();
        if(i>=m){
            return n-j;
        }
        if(j>=n){
            return m-i;
        }
       if(a.charAt(i)==b.charAt(j)){
            return find(a,b,i+1,j+1,dp);
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int insert=1+find(a,b,i,j+1,dp);
        int delete=1+find(a,b,i+1,j,dp);
        return dp[i][j]=Math.min(insert,delete);
    }
    public int minDistance(String word1, String word2) {
        int dp[][]=new int[word1.length()][word2.length()];
        for(int i=0;i<dp.length;i++){
            for(int j=0;j<dp[0].length;j++){
                dp[i][j]=-1;
            }
        }
        return find(word1,word2,0,0,dp);
    }
}
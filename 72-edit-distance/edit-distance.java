class Solution {
    int find(String word1, String word2,int i, int j, int dp[][]){
        if(i>=word1.length()) return word2.length()-j;
        if(j>=word2.length()) return word1.length()-i;
        if(word1.charAt(i)==word2.charAt(j)){
            return find(word1, word2, i+1, j+1,dp);
        }
        if(dp[i][j]!=-1) return dp[i][j];
        int ins = 1+find(word1, word2, i, j+1,dp);
        int del = 1+find(word1, word2, i+1, j,dp);
        int rep = 1+find(word1, word2, i+1, j+1,dp);
        return dp[i][j]=Math.min(ins, Math.min(del,rep));
    }
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for(int i=0; i<dp.length; i++){
            Arrays.fill(dp[i],-1);
        }
        return find(word1, word2, 0, 0, dp);
    }
}
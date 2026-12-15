class Solution {
    public void bfs(ArrayList<ArrayList<Integer>>lis,boolean vis[],int st){
        Queue<Integer>q=new LinkedList<>();
        q.add(st);
        vis[st]=true;
        while(!q.isEmpty()){
            int curr=q.remove();
            for(int i=0;i<lis.get(curr).size();i++){
                int rem=lis.get(curr).get(i);
                if(!vis[rem]){
                    q.add(rem);
                    vis[rem]=true;
                }
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>>lis=new ArrayList<>();
        int n=isConnected.length;
        for(int i=0;i<n;i++){
            lis.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
         for(int j=0;j<isConnected[0].length;j++){
            if(isConnected[i][j]==1){
                lis.get(i).add(j);
            }
         }
         }
         int count=0;
         boolean vis[]=new boolean[n];
         for(int i=0;i<lis.size();i++){
              if(!vis[i]){
                bfs(lis,vis,i);
                count++;
              }
         }
         return count;
    }
}
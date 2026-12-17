class Solution {
    public boolean isBipartite(int[][] graph) {
      ArrayList<ArrayList<Integer>>ans=new ArrayList<>();
      for(int i=0;i<graph.length;i++){
        ans.add(new ArrayList<>());
      }
      for(int i=0;i<graph.length;i++){
        for(int j=0;j<graph[i].length;j++){
          int r=i;
          int c=graph[i][j];
          ans.get(r).add(c);
          
        }
      }
      Queue<Integer>q=new LinkedList<>();
      boolean vis[]=new boolean[ans.size()];
      int color[]=new int[ans.size()];
      for(int i=0;i<ans.size();i++){
        color[i]=-1;
      }
      for(int i=0;i<ans.size();i++){
        if(!vis[i]){
          q.add(i);
          vis[i]=true;
          color[i]=1;
          while(!q.isEmpty()){
            int curr=q.remove();
            for(int j=0;j<ans.get(curr).size();j++){
              int nei=ans.get(curr).get(j);
              if(!vis[nei]){
                vis[nei]=true;
                color[nei]=1-color[curr];
                q.add(nei);
              }
              else if(color[nei]==color[curr]){
                return false;
              }
            }
          }
        }
      }
      return true;
    }
}

class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        if(source==destination){
            return true;
        }
        ArrayList<ArrayList<Integer>>lis=new ArrayList<>();
        for(int i=0;i<n;i++){
            lis.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];

            lis.get(u).add(v);
            lis.get(v).add(u);
        }
        Queue<Integer>q=new LinkedList<>();
        boolean vis[]=new boolean[n];
        q.add(source);
        vis[source]=true;
        while(!q.isEmpty()){
            int curr=q.remove();
           for(int i=0;i<lis.get(curr).size();i++){
                int nei=lis.get(curr).get(i);
                if(nei==destination){
                    return true;
                }
                if(!vis[nei]){
                q.add(nei);
                vis[nei]=true;
                }
            }
        }
        return false;
    }
}
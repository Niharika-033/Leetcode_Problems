class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        Queue<Integer>q=new LinkedList<>();
        boolean vis[]=new boolean[rooms.size()];
         q.add(0);
         vis[0]=true;
         while(!q.isEmpty()){
            int curr=q.remove();
            for(int i=0;i<rooms.get(curr).size();i++){
                int nei=rooms.get(curr).get(i);
                if(!vis[nei]){
                    vis[nei]=true;
                    q.add(nei);
                }
            }
         }
         for(int i=0;i<vis.length;i++){
            if(vis[i]==false){
                return false;
            }
         }
         return true;

    }
}
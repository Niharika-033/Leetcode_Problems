
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        ArrayList<ArrayList<Integer>>al=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                int u=i;
                int v=graph[i][j];
                al.get(v).add(u);
            }
        }
        Queue<Integer>q=new LinkedList<>();
        int outdeg[]=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            outdeg[i]=graph[i].length;
        }
        for(int i=0;i<outdeg.length;i++){
            if(outdeg[i]==0){
                q.add(i);
            }
        }
        ArrayList<Integer>ans=new ArrayList<>();
        while(!q.isEmpty()){
            int curr=q.remove();
            ans.add(curr);
            for(int i=0;i<al.get(curr).size();i++){
                int v=al.get(curr).get(i);
                outdeg[v]--;
                if(outdeg[v]==0){
                    q.add(v);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}

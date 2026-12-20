class Solution {
    int parent[];
    public void parent(int n){
        parent=new int[n+1];
        for(int i=0;i<=n;i++){
            parent[i]=i;
        }
    }
    public  int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    public  void isUnion(int i,int j){
        int px=find(i);
        int py=find(j);
        if(px==py){
            return;
        }
        parent[px]=py;
    }
    public int[] findRedundantConnection(int[][] edges) {
        int arr[]=new int[2];
        parent(edges.length);
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            if(find(u)==find(v)){
                arr[0]=u;
                arr[1]=v;
                return arr;
            }
             isUnion(u,v);
        }
                
                
          
        return arr;
    }
}
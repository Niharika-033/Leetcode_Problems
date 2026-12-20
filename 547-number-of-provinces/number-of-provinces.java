class Solution {
    int parent[];
    public  void parent(int n){
        parent=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
    }
    public int find(int x){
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

    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        parent(n);
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[i].length;j++){
                if(isConnected[i][j]==1){
                    isUnion(i,j);
                }
            }
        }
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<parent.length;i++){
            set.add(find(i));
        }
        return set.size();
    }
}
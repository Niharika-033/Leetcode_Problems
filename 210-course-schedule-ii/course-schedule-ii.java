class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int arr[]=new int[numCourses];
        ArrayList<ArrayList<Integer>>al=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<prerequisites.length;i++){
            int u=prerequisites[i][1];
            int v=prerequisites[i][0];
            al.get(u).add(v);
        }
        int indeg[]=new int[numCourses];
        for(int i=0;i<prerequisites.length;i++){
            int v=prerequisites[i][0];
            indeg[v]++;
        }
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        int idx=0;
        while(!q.isEmpty()){
            int curr=q.remove();
            arr[idx]=curr;
            idx++;
            for(int i=0;i<al.get(curr).size();i++){
                int nei=al.get(curr).get(i);
                indeg[nei]--;
                if(indeg[nei]==0){
                    q.add(nei);
                }
            }
        }
        if(idx!=numCourses){
            return new int[0];
        }
        return arr;
    }
}

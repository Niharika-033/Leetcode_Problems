class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>>ans=new ArrayList<>();
        for(int i=0;i<n;i++){
            ans.add(new ArrayList<>());
        }
        for(int i=0;i<flights.length;i++){
            int u=flights[i][0];
            int v=flights[i][1];
            int w=flights[i][2];

            ArrayList<Integer>lis=new ArrayList<>();
            lis.add(v);
            lis.add(w);

            ans.get(u).add(lis);
        }

        int[][]dist=new int[n][k+2];
        for(int i=0;i<n;i++){
            Arrays.fill(dist[i],Integer.MAX_VALUE);
        }

        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        pq.add(new int[]{0,src,0});
        dist[src][0]=0;

        while(!pq.isEmpty()){
            int curr[]=pq.remove();
            int d=curr[0];
            int u=curr[1];
            int stops=curr[2];

            if(u==dst){
                return d;
            }

            if(stops==k+1){
                continue;
            }

            if(d>dist[u][stops]){
                continue;
            }

            for(int i=0;i<ans.get(u).size();i++){
                ArrayList<Integer>nei=ans.get(u).get(i);
                int v=nei.get(0);
                int wt=nei.get(1);

                if(dist[v][stops+1]>d+wt){
                    dist[v][stops+1]=d+wt;
                    pq.add(new int[]{d+wt,v,stops+1});
                }
            }
        }

        return -1;
    }
}
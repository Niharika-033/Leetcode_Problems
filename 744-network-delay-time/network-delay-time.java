class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>> ans = new ArrayList<>();
           for(int i=0;i<=n;i++){
            ans.add(new ArrayList<>());
        }
           for(int i=0;i<times.length;i++){
            int u=times[i][0];
            int v=times[i][1];
            int w=times[i][2];
          ArrayList<Integer> lis = new ArrayList<>();
            lis.add(v);
            lis.add(w);

            ans.get(u).add(lis);
        }
          ArrayList<Integer> dis = new ArrayList<>();

        for(int i=0;i<=n;i++){
            dis.add(Integer.MAX_VALUE);
        }
         PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
          dis.set(k,0);
        pq.add(new int[]{0,k});

        while(!pq.isEmpty()){
            int[] curr=pq.remove();

            int d=curr[0];
            int u=curr[1];

            if(d>dis.get(u)){
                continue;
            }

            for(int i=0;i<ans.get(u).size();i++){
                ArrayList<Integer> edge=ans.get(u).get(i);

                int v=edge.get(0);
                int wt=edge.get(1);

                if(dis.get(v)>d+wt){
                    dis.set(v,d+wt);
                    pq.add(new int[]{dis.get(v),v});
                }
            }
        }

        int max=0;

        for(int i=1;i<=n;i++){
            if(dis.get(i)==Integer.MAX_VALUE){
                return -1;
            }

            max=Math.max(max,dis.get(i));
        }

        return max;
    }
}
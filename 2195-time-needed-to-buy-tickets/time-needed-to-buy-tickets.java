class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
      Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<tickets.length;i++){
            q.add(i);
         }
        int time=0;
       while(!q.isEmpty()){
            int idx=q.remove();
            tickets[idx]--;
            if(tickets[idx]>0){
                q.add(idx);
            }
            time++;
            if(tickets[idx]==0 && idx==k){
                return time;
            }
        }
        return time;
    }
}

   
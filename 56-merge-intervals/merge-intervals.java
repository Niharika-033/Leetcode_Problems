class Solution {
  public int[][] merge(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
        List<int[]>res=new ArrayList<>();
        res.add(intervals[0]);
        for(int i=1;i<n;i++){
            int st=intervals[i][0];
            int ed=intervals[i][1];
            if(res.get(res.size()-1)[1]>=st){
                res.get(res.size()-1)[1]=Math.max(ed,res.get(res.size()-1)[1]);
            }
            else{
                res.add(intervals[i]);
            }
            // int[] lastinterval=res.get(res.size()-1);
            // if(lastinterval[1]>=intervals[i][0] && lastinterval[1]<=intervals[i][1]){
            //     lastinterval[1]=intervals[i][1];
            // }
            // else if(lastinterval[1]<intervals[i][0]){
            //     res.add(intervals[i]);
            // }
        }
        return res.toArray(new int[res.size()][]);
    }
     
}







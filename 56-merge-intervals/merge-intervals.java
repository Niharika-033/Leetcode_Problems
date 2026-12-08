class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> Integer.compare(a[0],b[0]));
        ArrayList<int[]> lis=new ArrayList<>();
        lis.add(intervals[0]);
        for(int i=0;i<intervals.length;i++){
           int st=intervals[i][0];
           int ed=intervals[i][1];
           if(lis.get(lis.size()-1)[1]>=st){
            lis.get(lis.size()-1)[1]=Math.max(lis.get(lis.size()-1)[1],ed);
           }
           else{
            lis.add(intervals[i]);
           }
        }
        return lis.toArray(new int[lis.size()][]);
    }
}
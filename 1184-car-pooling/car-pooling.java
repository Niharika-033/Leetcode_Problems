class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int arr[]=new int[1001];
        for(int i=0;i<trips.length;i++){
            int inc=trips[i][0];
            int st=trips[i][1];
            int ed=trips[i][2];
            arr[st]=arr[st]+inc;
            arr[ed]=arr[ed]-inc;

        }
        int c=0;
        for(int i=0;i<arr.length;i++){
          c=c+arr[i];
          if(c>capacity){
            return false;
          }
        }
        return true;
    }
}
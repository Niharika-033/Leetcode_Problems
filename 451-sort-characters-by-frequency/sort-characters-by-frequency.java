class Solution {
    public String frequencySort(String s) {
        int arr[][]=new int[128][2];
        for(int i=0;i<s.length();i++){
            char a=s.charAt(i);
            arr[a][0]=a;
            arr[a][1]++;
        }
        Arrays.sort(arr,(a,b) -> (b[1]-a[1]));
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            if(arr[i][1]==0)continue;
            for(int j=0;j<arr[i][1];j++){
                sb.append((char)arr[i][0]);
            }
        }
        return sb.toString();
    }
}
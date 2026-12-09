class Solution {
    public String countAndSay(int n) {
        if(n==1)return "1";
        String ans="1";
        for(int j=2;j<=n;j++){
            String s="";
            int count=1;
            char arr[]=ans.toCharArray();
            char fir=arr[0];
            int l=0;
            for(int i=1;i<arr.length;i++){
                l=i;
                if(fir==arr[i]){
                    count++;
                }
                else{
                    s=s+count+fir;
                    fir=arr[i];
                    count=1;
                }
            }
            s=s+count+fir;
            ans=s;
        }
        
        return ans;
    }
}

class Solution {
    public static int expand(String s,int left,int right){
        int count=0;
        while(left>=0 && right<s.length()){
            if(s.charAt(left)!=s.charAt(right)){
                break;
            }
            left--;
            right++;
            count++;
        }
        return count;
    }
    public int countSubstrings(String s) {
        int a=0;
        for(int i=0;i<s.length();i++){
            int odd=expand(s,i,i);
            int even=expand(s,i,i+1);
            a=a+odd+even;
        }
         return a;
    }
}

    
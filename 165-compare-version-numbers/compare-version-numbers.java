class Solution {
    public int compareVersion(String ver1, String ver2) {
        int i=0;
        int j=0;
        while(i<ver1.length() || j<ver2.length()){
            int v1=0;
            int v2=0;
            while(i<ver1.length() && ver1.charAt(i)!='.'){
                v1=v1*10+(ver1.charAt(i)-'0');
                i++;
            }
            while(j<ver2.length() && ver2.charAt(j)!='.'){
                v2=v2*10+(ver2.charAt(j)-'0');
                j++;
            }
            if(v1>v2){
                return 1;
            }
            else if(v1<v2){
                return -1;
            }
                i++;
                j++;
            
        }
        return 0;
    }
}
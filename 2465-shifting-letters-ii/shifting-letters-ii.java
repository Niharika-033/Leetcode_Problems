
class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int arr[] = new int[s.length()+1];
        for(int i=0; i<shifts.length; i++) {
            int st = shifts[i][0];
            int ed = shifts[i][1];
            int dir = shifts[i][2];
            if(dir == 1) {
                arr[st] = arr[st] + 1;
                arr[ed+1] = arr[ed+1] - 1;
            }
            else {
                arr[st] = arr[st] - 1;
                arr[ed+1] = arr[ed+1] + 1;
            }
        }
        StringBuilder sb = new StringBuilder();
        int sum = 0;
        for(int i=0; i<s.length(); i++) {
            sum = (sum + arr[i]) % 26;
            if(sum < 0) 
            sum += 26;
        char sc = (char)('a' + ((s.charAt(i) - 'a' + sum) % 26));
            sb.append(sc);
        }
    return sb.toString();
    }
}

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        // ArrayList<Integer>ans=new ArrayList<>();
        // if(s.length()<p.length()){
        //     return ans;
        // }
        // int freq1[]=new int[26];
        // for(int i=0;i<p.length();i++){
        //     freq1[s.charAt(i)-'a']++;
        // }
        // int freq2[]=new int[26];
        // for(int j=0;j<p.length();j++){
        //     freq2[p.charAt(j)-'a']++;
        // }
        // for(int i=0;i<s.length()-p.length();i++){
        //     if(Arrays.equals(freq1,freq2)){
        //         ans.add(i);
        //     }
        //     freq1[s.charAt(i+p.length())-'a']++;
        //     freq1[s.charAt(i)-'a']--;
        // }
        // if(Arrays.equals(freq1,freq2)){
        //     ans.add(s.length()-p.length());
        // }
        // return ans;

   
        List<Integer> ans = new ArrayList<>();
        int n = s.length();
        int m = p.length();
        
        if (n < m) {
            return ans;
        }
        
        // Sort pattern string p once
        char[] pChars = p.toCharArray();
        Arrays.sort(pChars);
        
        // Slide window across s
        for (int i = 0; i <= n - m; i++) {
            // Extract and sort current substring
            char[] subChars = s.substring(i, i + m).toCharArray();
            Arrays.sort(subChars);
            
            if (Arrays.equals(pChars, subChars)) {
                ans.add(i);
            }
        }
        
        return ans;
    }
}

  
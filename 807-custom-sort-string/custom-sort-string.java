class Solution {
    public String customSortString(String order, String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        
        String ans = "";
        
        for (int i = 0; i < order.length(); i++) {
            char ch = order.charAt(i);
            if (map.containsKey(ch)) {
                int count = map.get(ch);
                for (int j = 0; j < count; j++) {
                    ans = ans + ch;
                }
                map.remove(ch);
            }
        }
        
        for (char ch : map.keySet()) {
            int count = map.get(ch);
            for (int j = 0; j < count; j++) {
                ans = ans + ch;
            }
        }
        
        return ans;
    }
}

   
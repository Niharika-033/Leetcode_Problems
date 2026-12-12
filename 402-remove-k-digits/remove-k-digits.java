class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < num.length(); i++) {
            char current = num.charAt(i);
            while (!st.isEmpty() && k > 0 && st.peek() > current) {
                st.pop();
                k--;
            }
            if (!st.isEmpty() || current != '0') {
                st.push(current);
            }
        }
        while (!st.isEmpty() && k > 0) {
            st.pop();
            k--;
        }
        if (st.isEmpty()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        
        return sb.reverse().toString();
    }
}

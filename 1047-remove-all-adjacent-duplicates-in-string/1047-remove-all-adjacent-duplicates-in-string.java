class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st  = new Stack<>();
        for(int i = 0; i<s.length(); i++){
            char ch = s.charAt(i);

        if(!st.isEmpty() && st.peek()==ch){
            st.pop();
        }else{
            st.push(ch);
        }

        }
        
        StringBuilder str = new StringBuilder();

        for(int i = 0; i < st.size(); i++) {
            str.append(st.get(i));
        }

        return str.toString();
      
    }
}
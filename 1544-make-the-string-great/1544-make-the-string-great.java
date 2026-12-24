
import java.util.*;

class Solution {
    public String makeGood(String s) {

        Stack<Character> st = new Stack<>();

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(!st.isEmpty() && Math.abs(st.peek() - ch) == 32) {
                st.pop();
            }
            else {
                st.push(ch);
            }
        }

        StringBuilder ans = new StringBuilder(); // ye har data type ko string me convert kr deta hai.

        while(!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();// jb pop hokr bahar aagye ga toh utla hokr aayega , iseliye
                                        //reverse kr rhe hai!
    }
}

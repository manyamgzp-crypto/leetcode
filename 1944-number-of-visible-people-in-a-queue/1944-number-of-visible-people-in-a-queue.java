class Solution {
    public int[] canSeePersonsCount(int[] heights) {
       int n = heights.length;

        int[] answer = new int[n];

        Stack<Integer> st = new Stack<>();

        // Right to Left traversal
        for(int i = n - 1; i >= 0; i--) {

            // Remove shorter people
            while(!st.isEmpty() &&
                  heights[st.peek()] < heights[i]) {

                st.pop();
                answer[i]++;
            }

            // Count the first taller person
            if(!st.isEmpty()) {
                answer[i]++;
            }

            // Push current index
            st.push(i);
        }

        return answer;  
    }
}
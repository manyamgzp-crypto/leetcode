class Solution {
    public int[] plusOne(int[] digits) {



        for(int i = digits.length - 1; i >= 0; i--) {
            if(digits[i] < 9) {
                digits[i]++;
                return digits;
            }                         
                            // if(digits[2] < 9)
                            // if(9 < 9) // FALSE
           else{ digits[i] = 0; 
           } // ye tabhi chalega jb if condition true nhi hoga
        }

        int[] ans = new int[digits.length + 1];
        ans[0] = 1;

        return ans;
    }
}
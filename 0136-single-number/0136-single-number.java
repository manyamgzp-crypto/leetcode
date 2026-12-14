class Solution {
    public int singleNumber(int[] nums) {
        
        int ans=0;
        for(int i = 0; i<=nums.length-1;i++){
            ans=ans^nums[i];//common elemnt ko nhi leta;

        }
        return ans;
    }
}
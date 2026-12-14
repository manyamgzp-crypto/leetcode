class Solution {
    public int missingNumber(int[] nums) {
       
       int sumindex =0;
       int sumnumbers=0;
       int ans=0;

        for(int i=1;i<=nums.length;i++){
          sumindex=sumindex+i;

          sumnumbers=sumnumbers+nums[i-1];

        //   ans= sumnumbers-sumindex;

        }ans= sumindex-sumnumbers;
        return ans;
    }
}
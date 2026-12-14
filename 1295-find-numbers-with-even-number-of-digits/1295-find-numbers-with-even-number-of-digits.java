class Solution {
    public int findNumbers(int[] nums) {
        
        // int digits=0;
        int ans=0;
        for(int i =0; i<nums.length; i++){
            int digits=0;
            int num= nums[i];

        while(num>0){
            num=num/10;
            //  int digits=0;
            digits++;
        }if(digits%2==0){
            ans++;
        }
    }return ans ;
}
}
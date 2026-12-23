class Solution {
    public long extremumRatioSum(int[] nums) {
        long count =1;
        long ans =0;
     for ( int i=1; i < nums.length; i++){
 if(nums[i]==nums[i-1])count++;
 else{
    ans+= count * (count+1)/2;
    count=1;
 }
     }   
     ans += count * (count + 1) / 2;
      return ans;
    }
}
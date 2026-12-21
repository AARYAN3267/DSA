class Solution {
    public long countPairs(int[] nums, int d) {
 int sum [] = new int [nums.length];
 for( int i =0 ; i < nums.length ; i++){
    sum[i]= digit(nums[i]);
 }
 long ans=0;
 int freq [] = new int [82];
 for (int j = d ; j< nums.length; j++){
    freq[sum[j-d]]++;
    ans+= freq[sum[j]];
 }
 return ans;
    }
    private int digit( int n){
        int s =0;
        while(n>0){
            s+= n%10;
            n /=10;
        
    }
    return s;
}}
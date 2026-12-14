class Solution {
    public long maxProduct(int[] nums) {
      long max;
      long first=0;
      long sec = 0;
      for(int a : nums){
        if(Math.abs(a)> Math.abs(first)){
            sec= first;
            first = a;
        }
        else {
            if(Math.abs(a)> Math.abs(sec))sec= a;
        }
      }
      max = first*sec;
      if(max<=0) max =(long)(max * Math.pow(-10,5));
      else {max = (long)(max * Math.pow(10,5)); }
      return max;
    }
}
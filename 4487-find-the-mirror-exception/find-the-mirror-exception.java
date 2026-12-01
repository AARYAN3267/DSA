class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set= new HashSet<>();
     for(int a: nums){
        set.add(a);
     } 
     for(int a: set){
        int copy=a;
        int rev=0;
        while(a!=0){
        rev= rev*10 + (a%10);
        a/=10;
        }
        if(!set.contains(rev))return copy;
     }
     return -1;  
    }
}
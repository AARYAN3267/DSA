class Solution {
    public int maxOperations(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
    int count =0 ;
     for(int a : nums){
        int b= k-a;
        if(map.getOrDefault(b,0)>0){
            map.put(b,map.get(b)-1);
            count++;
        }
        else{
             map.put(a,map.getOrDefault(a,0)+1); 
        }
     }
     return count;
    }
}
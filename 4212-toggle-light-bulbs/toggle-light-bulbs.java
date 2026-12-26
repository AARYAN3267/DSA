class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
     boolean arr []= new boolean[101];
     for(int a: bulbs){
        arr[a]= !arr[a];
     }
     List <Integer> ans =  new ArrayList<>();
     for(int i =0 ; i< arr.length ;  i++){
        if(arr[i])ans.add(i);
     } 
     return ans;  
    }
}
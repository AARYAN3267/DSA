class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
      int arr[]=new int [26];
      for(char c : word.toCharArray()){
        arr[c-'a']++;
      }
      int ans=0;
       for(int i =0 ; i< chars.length(); i++){
        char ch = chars.charAt(i);
        if(arr[ch-'a']==0)ans+=0;
        else if( arr[ch-'a'] <= limits[i])ans+=arr[ch-'a'];
        else{ ans+= limits[i];}
       } 
       return ans;
    }
}
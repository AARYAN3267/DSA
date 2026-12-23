class Solution {
    public int minDeletion(String s, int k) {
       int [] freq = new int [26];
       for(char ch : s.toCharArray()){
        freq[ch-'a']++;
       }
       int count =0;
       for(int a : freq){
        if(a>0)count++;
       }
       int remove = count-k;
       Arrays.sort(freq);
       int ans = 0;
       for (int i =0 ; i< freq.length && remove > 0 ; i++){
        if(freq[i]>0){
            ans+=freq[i];
            remove--;
        }
       }
return ans;
    }
}
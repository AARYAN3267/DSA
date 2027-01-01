class Solution {
    public int findPermutationDifference(String s, String t) {
     Map<Character,Queue<Integer>>map=  new HashMap<>();
      int idx =0;
      for(char c : t.toCharArray()){
        if(!map.containsKey(c)){
            map.put(c,new LinkedList<>());
        }
         map.get(c).offer(idx);
         idx++;
      }
      int total =0;
      for ( int i = 0; i<s.length();i++){
        char ch = s.charAt(i);
        int j = map.get(ch).poll();
        total+= Math.abs(i-j);
      }
      return total;    
    }
}
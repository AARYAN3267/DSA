class Solution {
    public boolean canAliceWin(int n) {
       if(n<10)return false;
       int pick=10;
     boolean  alice =true;
       while(n>=pick){
        n-=pick;
        pick--;
      alice = !alice;
       }
       return !alice; 
    }
}
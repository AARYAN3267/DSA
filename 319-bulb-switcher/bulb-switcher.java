class Solution {
    public int bulbSwitch(int n) {
     int ans=1 ;
     if(n==0)return 0;
     for(int i=2; i<=n ; i++){
        if(issqr(i))ans++;
     }
return ans;
    }
    private boolean issqr(int i){
        int num = (int)Math.sqrt(i);
    
    return (num*num == i);
    }
}
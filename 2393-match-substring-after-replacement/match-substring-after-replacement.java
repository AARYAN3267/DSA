class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
       int n= s.length();
       int m = sub.length();
       boolean map[][]= new boolean [128][128];
       for( char [] a: mappings){
        map[a[0]][a[1]]= true;
       } 
       for( int i=0; i<=n-m;i++){
        boolean isval=true;
        for( int j=0; j<m; j++){
            char a=s.charAt(i+j);
            char b= sub.charAt(j);
            if(a!=b&& !map[b][a]){
                isval=false;
                break;
            }
        }
        if(isval)return true;
       }
       return false;
    }
}
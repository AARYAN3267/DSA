class Solution {
    int maxR;
    int maxC;
    private void dfs (int [][]arr , boolean [][]isval , int i , int j){
if(i>=arr.length || i< 0 || j>=arr[0].length || j<0 || isval[i][j] || arr[i][j]==0)return;

isval[i][j]= true;
maxR= Math.max(maxR, i);
maxC = Math.max(maxC , j);
dfs(arr , isval , i+1,j);
dfs(arr , isval , i-1,j);
dfs(arr , isval , i,j+1);
dfs(arr , isval , i,j-1);
    }
    public int[][] findFarmland(int[][] land) {
        int n= land.length ;
         int m = land[0].length;
            boolean isval[][] = new boolean [n][m];
            ArrayList < int []> list = new ArrayList<>();
            for( int i =0 ; i< n ; i++){
                for (int j = 0 ; j< m ; j++){
                    if (isval[i][j]!=true && land[i][j]==1){
                        maxR= i;
                        maxC =j;
                        dfs(land , isval , i , j);
                        list.add(new int []{i , j , maxR , maxC});
                    }
                }
            }
 return list.toArray(new int [list.size()][]);
    }
}
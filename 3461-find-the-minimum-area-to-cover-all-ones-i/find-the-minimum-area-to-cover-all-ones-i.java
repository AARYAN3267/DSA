class Solution {
    public int minimumArea(int[][] grid) {
        int minI = grid.length;
        int maxI = 0;
        int minJ = grid[0].length;
        int maxJ = 0;
    for(int i =0 ; i < grid.length ; i ++){
        for (int j =0 ; j < grid[0].length; j++){
            if(grid[i][j]==1){
minI = Math.min(minI , i );
minJ = Math.min(minJ , j);
maxI = Math.max(maxI, i);
maxJ = Math.max(maxJ , j);

            }
        }
    } 
    return (maxJ-minJ+1)*(maxI-minI+1);   
    }
}
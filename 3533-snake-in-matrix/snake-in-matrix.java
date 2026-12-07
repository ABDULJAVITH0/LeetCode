class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int pos=0;
        int[][] grid=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=(i*n)+j;
            }
        }
        int i=0,j=0;
        for(String cmd:commands){
            if(cmd.equals("RIGHT")){
                pos=grid[i][++j];
            }
            else if(cmd.equals("DOWN")){
                pos=grid[++i][j];
            }
            else if(cmd.equals("UP")){
                pos=grid[--i][j];
            }
            else{
                pos=grid[i][--j];
            }
        }
        return pos;
    }
}
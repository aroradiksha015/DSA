public class GridWays {
    public static int gridways(int grid[][],int x, int y){
        //base case

        if(x==grid.length||y==grid[0].length)
        {
            return 0;
        }
        else if(x==grid.length-1&& y==grid.length-1){
            return 1;

        }

        //down
        int one= gridways(grid, x+1, y);

        //right
        int two= gridways(grid, x, y+1);
        return one+two;
    }
    public static void main(String[] args) {
        int n=3;
        int m=3;
        int grid[][]= new int[n][m];
        System.out.println(gridways(grid, 0, 0));
        
    }
    
}

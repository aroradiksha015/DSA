public class Nqueens {
    public static boolean isSafe(char board[][],int row,int col){
        //vertical up
        for(int i=row-1;i>=0;i--){
            if(board[i][col]=='Q'){
               return false;
            }
        }

        //diagonal left
        for(int i=row-1,j=col-1;i>=0&&j>=0;i--,j--){
                if(board[i][j]=='Q')
                {
                    return false;
                }
            }

        //diagonal right
         for(int i=row-1,j=col+1;i>=0&&j<board.length;i--,j++){
                if(board[i][j]=='Q')
                {
                    return false;
                }
            }
        return true;
    }
    public static boolean  nQueens(char board[][], int row)
    //public static void nQueens(char board[][], int row)
    {
        if(row==board.length){
            //printBoard(board);
            count++;
            return  true;
        }
        //recursion
        for(int i=0;i<board.length;i++){
            if(isSafe(board,row,i)){
                  board[row][i]='Q';
               //nQueens(board, row+1);
               if(nQueens(board, row+1))
               {
                return true;
               }
               board[row][i]='x';

            }
          
        }
        return false;
    }
    static int count =0;
    public static void printBoard(char board[][]){
        System.out.println("*****");
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board.length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int n=2;
        char board[][]=new char[n][n];
        //initailization
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='x';
            }
        }
        if(nQueens(board,0)){
            System.out.println("Soln exists");
            printBoard(board);
        }else{
            System.out.println("soln doesnot exist");
        }
       // System.out.println(count);
    }
    
}

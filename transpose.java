public class transpose {
    public static void transpose1(int mat[][]){
        int rows=mat.length;
        int col=mat[0].length;
        int transpose[][]=new int[col][rows];
        for(int i= 0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                transpose[j][i]= mat[i][j];
            }
        }
        for(int i=0;i<transpose.length;i++){
            for(int j=0;j<transpose[0].length;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }

    }
    public static void main(String args[]){
        int mat[][]={{11,12,13},
                   {21,22,23}};
                   transpose1(mat);
    }
    
}

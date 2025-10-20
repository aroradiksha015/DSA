// package 2D Arrays;

public class DiagonalSum {
    public static int sum(int matrix[][]){//O(n^2)
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(i==j){
                    sum+=matrix[i][j];
            }else if(i+j==(matrix.length-1)){
                sum+=matrix[i][j];

            }
            }
        }
        return sum;
    }
    public static int opSum(int matrix[][]){//O(n)
        int sum=0;
    for(int i=0;i<matrix.length;i++){
        
        sum+=matrix[i][i];
        if(i!= matrix.length-1-i){
            sum+=matrix[i][matrix.length-1-i];
        }

    }
    return sum;
    }
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},{5,6,7},{9,10,11}};
        //System.out.println(sum(matrix));
        System.out.println(opSum(matrix));


    }
    
}

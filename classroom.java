// package 2D Arrays;
import java.util.*;
public class classroom {
    public static int largest(int arr[][]){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                largest=Math.max(largest,arr[i][j]);
            }}
            return largest;
    }
    public static int minimum(int arr[][]){
        int minimum=Integer.MAX_VALUE;
     for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                minimum = Math.min(minimum,arr[i][j]);
                
                }
            }
            return minimum;
        }

    public static boolean matrixSearch(int arr[][], int key){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==key){
                    System.out.println("Array is found at "+ i+" "+j);
                    return true;

                }
            }
           
        }
         return false;
    }
    public static void main(String[] args) {
        int matrix[][]=new int[3][3];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[i][j]= sc.nextInt();
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        int target=9;
        matrixSearch(matrix, target);
        System.out.println(largest(matrix));
        System.out.println(minimum(matrix));
        sc.close();
    }
    
}

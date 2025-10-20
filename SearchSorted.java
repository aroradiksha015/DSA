public class SearchSorted {
    public static void search(int mat[][],int key){
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==key){
                    System.out.println("key is found at"+ i+" "+j);
                }
            }
        }
    }
    public static boolean StaircaseSearch(int mat[][], int key){
        int row=0;
        int col=mat.length-1;
        while(row<mat.length&&col>=0){
            if(mat[row][col]==key){
                System.out.println("Key is found at:"+row+","+col);
                return true;
            }
            if(key<mat[row][col]){
                col--;
            }else{
                row++;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int mat[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        int key= 39;
        //search(mat, key);
        System.out.println(StaircaseSearch(mat, key));
    }
    
}

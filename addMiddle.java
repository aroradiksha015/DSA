public class addMiddle {
    public static void AddMiddle(int arr[] , int index, int data){
        int newarr [] = new int[arr.length+1];
        for(int i=0;i<index;i++){
            newarr[i] = arr[i];
        }
        newarr[index] = data;
        for(int i=index+1;i<arr.length;i++){
            newarr[i+1]= arr[i];
        }
        for(int i=0;i<newarr.length;i++){
            System.out.println(newarr[i]);
        }
        
    }
    public static void main(String[] args) {
        int arr[] = { 1,2,3};
        AddMiddle(arr, 1, 5);

    }
    
}

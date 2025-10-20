// public class duplicates{
//     public static boolean findduplicates(int arr[]){
//         for(int i=0;i<arr.length;i++){
//             for(int j=i+1;j<arr.length;j++){
//                 if(arr[i]==arr[j]){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     public static void main(String[] args) {
//         int arr[]={1,2,3,4,1};
//         boolean result = findduplicates(arr);
//         System.out.println(result);
//     }
// }

import java.util.HashSet;

public class duplicates{
    public static boolean findduplicates(int arr[]){
        HashSet<Integer>set = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                return true;
            }else{
                set.add(arr[i]);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,2};
        boolean result = findduplicates(arr);
        System.out.println(result);

    }
}
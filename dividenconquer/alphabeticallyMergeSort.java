public class alphabeticallyMergeSort {
    public static String[] mergeSort(int arr[] , int lo , int hi){
        //basecase
        if(lo==hi){
            String A[] = { "arr[lo]" };
            return A;
        }
        int mid = lo+(hi-lo)/2;
        String arr1[] = mergeSort(arr, lo, mid);
        String arr2[] = mergeSort(arr, mid+1, hi);
        String arr3[] = merge(arr1,arr2);
    }
    public static void main(String[] args) {
        String arr[]={"sun","earth","venus","mercury"};
        String a[] = mergeSort(arr,0,arr.length-1);
    }
    
}

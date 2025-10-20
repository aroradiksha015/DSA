public class kadane {
    public static int kadanes(int arr[]){
        int ms = Integer.MIN_VALUE;
        int largestNegative = Integer.MIN_VALUE;
        boolean allNegative = true;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                allNegative = false;
            }
        largestNegative= Math.max(largestNegative,arr[i]);
    }
    int cs =0;
    for(int i=0;i<arr.length;i++){
        cs = cs+arr[i];
        if(cs<0){
            cs=0;
        }
        
            ms = Math.max(cs,ms);
    }
    return allNegative?largestNegative:ms;
}
    public static void main(String args[]){
        int arr[]={-2,-3,4,-1,-2,1,5,-3};
        System.out.println(kadanes(arr));


    }
}

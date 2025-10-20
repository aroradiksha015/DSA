public class MaxSubarray {
    public static int maxsubarray(int arr[]){
        int max_sum = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int sum=0;
                for(int k=i;k<j;k++){
                   sum+=arr[k];
                }
                if(max_sum< sum){
                    max_sum = sum;
                }

            }
           
        }
         return max_sum;

    }
    public static void main(String[] args) {
        int arr[]={1,-2,6,1,-3};
        System.out.println(maxsubarray(arr));
        
    }
    
}

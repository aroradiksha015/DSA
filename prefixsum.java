public class prefixsum{
    public static int maxSum(int arr[]){
        int prefixarr[]=new int [arr.length];
        prefixarr[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            prefixarr[i]=arr[i]+prefixarr[i-1];
        }
        int currsum=0;
        int maxSum = Integer.MIN_VALUE;
       for(int i=0;i<prefixarr.length;i++){
        int start=i;
        for(int j=i;j<prefixarr.length;j++) 
        {
            int end=j;
            currsum = start==0? prefixarr[end]:prefixarr[end]-prefixarr[start-1];
            if(maxSum<currsum){
                maxSum = currsum;
            }

        }
       }
       return maxSum;

    }
    public static void main(String[] args) {
        int arr[]={1,-2,6,-1,3};
        System.out.println(maxSum(arr));
    }
}
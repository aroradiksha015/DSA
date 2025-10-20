public class maxSubarray {
        public static int maxSubArray(int[] nums) {
            int sum=0;
            int maxSum = Integer.MIN_VALUE;
            for(int i=0;i<nums.length;i++)
            {
                int start = i;
                for(int j=0;j<nums.length;j++)
                {
                    int end=j;
                    for(int k= start;k<=end;k++)
                    {
                        sum+=nums[k];
                    }
                    if(maxSum<sum){
                        maxSum=sum;
                    }
                    sum=0;
                }
            }
            return maxSum;
        }
    public static void main(String[] args) {
    //    int nums[]= {-2,1,-3,4,-1,2,1,-5,4};
    int nums[]={-2,-1};
    // int nums[]={2,4,6,8,10};
    // int nums[]={1,-2,6,-1,3};
       System.out.println(maxSubArray(nums));


    }
    
}

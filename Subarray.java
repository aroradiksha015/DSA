public class Subarray {
    public static void Subarray(int numbers[])
    {
        int maxSum = Integer.MIN_VALUE;
        int minSum = Integer.MAX_VALUE;
        int ts=0;
        int sum=0;
        for(int i=0;i<numbers.length;i++)
        {
            int start = i;
            for(int j=i;j<numbers.length;j++){
                int end=j;
                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]+" ");
                    sum+=numbers[k];
                }ts++;
                if(sum<minSum)
                {
                    minSum = sum;
                }
                if(sum>maxSum)
                {
                    maxSum= sum;
                }

               System.out.println("the sum:"+sum);
               sum=0;
                System.out.println();

            }
            
            
            System.out.println();
    
        }
        System.out.println("Total Subarray:"+ts);
        System.out.println("Minimum Sum:"+minSum);
        System.out.println("Maximum Sum:"+maxSum);
    }
    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10};
        Subarray(numbers);
    }
    
}

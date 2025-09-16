import java.util.Stack;

public class maxHistogramArea {
    public static int maxArea(int arr[]){

        int maxArea = 0;
        Stack<Integer> s = new Stack<>();

        //nextsmallerleft
        int nsl [] = new int[arr.length];
        for(int i=0;i<arr.length;i++){

            while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i]= s.peek();
            }
            s.push(i);
        }

        s = new Stack<>();

        //nextsmallerRight

         int nsr [] = new int[arr.length];
        for(int i=arr.length-1;i>=0;i--){

            while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i] = arr.length;
            }else{
                nsr[i]= s.peek();
            }
            s.push(i);
        }

        //currentarea
        // width = nsr[i]-nsl[i]-1

        for(int i=0;i<arr.length;i++){
             int height = arr[i];
             int width = nsr[i] - nsl[i]-1;
             int currArea = height*width;
             maxArea = Math.max(maxArea, currArea);
        }
        return maxArea;
    }
    public static void main(String[] args) {
        int heights[]={2,1,5,6,2,3};
        System.out.println(maxArea(heights));

    }
}

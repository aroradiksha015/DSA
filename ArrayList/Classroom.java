import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
//import java.util.*;
public class Classroom{
    public static void swap(ArrayList<Integer>list, int idx1,int idx2){
        int temp= list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2,temp);
        
    }
public static void main(String[] args) {
    ArrayList<Integer>list = new ArrayList<>();
    ArrayList<String>list1=new ArrayList<>();
    ArrayList<Boolean>list2=new ArrayList<>();

    //add Elements - O(1)
    list.add(2);
    list.add(5);
    list.add(9);
    list.add(3);
    list.add(6);

    //Reverse the ArrayList

    // list.reverse();
    // System.out.println(list);

    // for(int j=list.size()-1;j>=0;j--){ //O(n)
    //     System.out.println(list.get(j));
    // }

    //Print the Maximum in Array List

    // int ArrayMax = Integer.MIN_VALUE;
    // for(int i=0;i<list.size();i++){
    //     // if(list.get(i)>ArrayMax)
    //     // {
    //     //     ArrayMax = list.get(i);
    //     // }
    //     ArrayMax = Math.max(list.get(i),ArrayMax);
    // }
    // System.out.println("The maximum element :"+ ArrayMax);

    //swapping two numbers

    // System.out.println(list);
    // int idx1 = 1, idx2 =2;
    // swap(list, idx1, idx2);
    // System.out.println(list);



    // Collections.reverse(list);
    // System.out.println(list);

    // System.out.println(list);

    // //Get Element - O(1)
    // int el = list.get(2);
    // System.out.println(el);

    // //Remove Element - O(n)
    // list.remove(2);
    // System.out.println(list);

    // list.set(2,10);
    // System.out.println(list);

    // System.out.println(list.contains(1));
    // System.out.println(list.contains(3));

    // list.add(1,9);
    // System.out.println(list);

    // list.add(0,24); //O(n)
    // System.out.println(list);

    // System.out.println(list.size());

    // //print the arrayList
    // for(int i=0;i<list.size();i++){
    //     System.out.println(list.get(i));
    // }

    //Sorting the list
    System.out.println(list);
    Collections.sort(list);
    System.out.println(list);

    Collections.sort(list,Collections.reverseOrder());
    System.out.println(list);




}
}
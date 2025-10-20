
public class LinearSearch{
    public static int LinearSearch(int numbers[],int key){
        for(int i=0;i<numbers.length;i++)
        {
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    // public static int menuSearch(String menu[],String item){
    //     for(int i= 0;i<menu.length;i++){
    //         if(menu[i]==item)
    //         {
    //             return i;
    //         }
    //     }
    //     return -1;
    // }
public static void main(String[] args) {
    int marks[]={2,4,6,8,10,12,14,16};
    // String menu [] = {"dosa","chole bhature","samosa","burger"};
    // String item = "samosa";
    // System.out.println(menuSearch(menu,item));
    int key=10;
    int index= LinearSearch(marks,key);
    if(index == -1){
        System.out.println("Element is not found");
    }else{
        System.out.println("Element is found at index:"+index);
    }

}
}
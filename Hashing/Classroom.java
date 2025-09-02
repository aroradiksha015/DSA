// import java.util.HashMap;
// import java.util.LinkedHashMap;
import java.util.TreeMap;

public class Classroom{
    public static void main(String[] args) {
        // HashMap<String,Integer> hm = new HashMap<>();

        // LinkedHashMap<String,Integer> hm  = new LinkedHashMap<>();
        TreeMap<String,Integer> hm  = new TreeMap<>();


        //Insert O(1)
        hm.put("India", 150);
        hm.put("China", 120);
        hm.put("USA", 50);

        System.out.println(hm);

        //get O(1)

        System.out.println(hm.get("India"));
        System.out.println(hm.get("Nepal"));

        //containsKey O(1)
        System.out.println(hm.containsKey("India"));
        System.out.println(hm.containsKey("Indonesia"));


        //remove 0(1)
        hm.remove("India");

        // System.out.println(hm.remove("USA"));

        // System.out.println(hm);

        System.out.println(hm.size());
        System.out.println(hm.isEmpty());

        hm.clear(); 
        System.out.println(hm);



    }
}
import java.util.HashMap;
import java.util.Set;


public class iteration {
    public static void main(String[] args) {

        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("India", 150);
        hm.put("China", 120);
        hm.put("USA", 50);
        hm.put("Bhutan", 10);
        hm.put("Nepal", 35);

        Set<String> keys = hm.keySet();

        for (String k : keys) {
            System.out.println(k+" "+ hm.get(k));
            
        }



        
    }
    
}

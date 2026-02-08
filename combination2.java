import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
public class combination2 {
    public static void main(String [] args){
        Map<String,ArrayList<Integer>>map=new HashMap<>();
        map.putIfAbsent("rahul",new ArrayList<>());
        map.putIfAbsent("Anita",new ArrayList<>());
        map.get("rahul").add(85);
        map.get("rahul").add(95);
        map.get("Anita").add(75);
        System.out.print(map.get("rahul"));
    }
}

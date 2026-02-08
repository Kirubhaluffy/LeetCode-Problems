import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
public class comb3logic {
    public static void main(String [] args){
        Map<String,ArrayList<String>>map=new HashMap<>();
        map.putIfAbsent("a",new ArrayList<>());
        map.putIfAbsent("b",new ArrayList<>());
        map.get("a").add("apple");
        map.get("a").add("ant");
        map.get("b").add("banana");
        map.get("b").add("bat");
        System.out.println(map);
}
}
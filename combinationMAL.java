import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
public class combinationMAL {
    public static void main(String args[]){
        Map<String, ArrayList<String>>map=new HashMap<>();
        map.putIfAbsent("color",new ArrayList<>());
        map.putIfAbsent("fruit",new ArrayList<>());
        map.get("color").add("red");
        map.get("color").add("orange");
        map.get("fruit").add("apple");
        map.get("fruit").add("banana");
        System.out.print(map);

        }
    }


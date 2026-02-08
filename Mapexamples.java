import java.util.HashMap;
import java.util.Map;
public class Mapexamples {
    public static void main(String[]args){
        Map<String,String>map=new HashMap<>();
        map.put("india","delhi");
        map.put("japan","tokyo");
        String capital = map.get("japan");
        System.out.println(capital);
        
    }
    
}

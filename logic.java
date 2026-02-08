import java.util.Map;
import java.util.HashMap;
public class logic {
    public static void main(String args[]){
        
        String[] fruits = {"apple", "banana", "apple", "apple", "banana"};
         int size = fruits.length;
        Map<String,Integer>map=new HashMap<>();

        for(int i=0;i<size;i++){
            if(map.containsKey(fruits[i])){
                int count = map.get(fruits[i]);
                map.put(fruits[i],count+1);

            }
            else{
                map.put(fruits[i],1);
            }
            
        }
         System.out.println(map);


    }
    
}

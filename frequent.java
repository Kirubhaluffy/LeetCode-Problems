import java.util.*;
public class frequent {
    
    void frequent(String s){
    Map<Character,Integer> map= new HashMap<>();

    for(int i=0;i<s.length();i++){
        char key = s.charAt(i);
    map.put(key,map.getOrDefault(key,0)+1);

    }
    for(Map.Entry<Character,Integer> box : map.entrySet()){
        System.out.print(box.getKey()+"="+box.getValue());

    }

    }
    public static void main(String args[]){
        frequent f = new frequent();
        f.frequent("capegemini");


    }
    
}

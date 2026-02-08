import java.util.*;
public class nonrepeat {
    Map<Character,Integer> map=new HashMap<>();
    char nonrepeatchar(String strs){
        for(int i =0;i<strs.length();i++){
            char c =strs.charAt(i);
            if(map.containsKey(c)){
                int freq = map.get(c);
                map.put(c,freq+1);
            }
            else{
                map.put(c,1);
            }
            

        }
        for(int i =0;i<strs.length();i++){
            char c = strs.charAt(i);
            if(map.get(c)==1){
            return c;
            }
        }
        return'_';

    }
    public static void main(String args[]){
        nonrepeat r =new nonrepeat();
        String strs ="swiss";
        System.out.print(r.nonrepeatchar(strs));

    }
    
}

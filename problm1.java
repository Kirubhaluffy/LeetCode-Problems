import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
public class problm1 {
    public static void main(String args[]){
        int[] num ={1,1,1,2,2,3};
        int size = num.length;
        Map<Integer,Integer> map =new HashMap<>();
        for(int i =0 ; i <size;i++){
            if(map.containsKey(num[i])){
                int count = map.get(num[i]);
                map.put(num[i],count+1);
            }
            else{
                map.put(num[i],1);
            }

        }
        System.out.println(map);


        
    }
    
}

import java.util.HashMap;
import java.util.Map;

public class aabbcb {
    Map<Integer,Integer>map=new HashMap<>();
    int abc(int[] num){
        for(int i =0;i<num.length;i++){
            if(map.containsKey(num[i])){
                int freq = map.get(num[i]);
                map.put(num[i],freq+1);
            }
            else{
                map.put(num[i],1);
            }
        }
        for(int i=0;i<num.length;i++){
            if(map.get(num[i])==1){

            return num[i];
            }
        }
        return -1;
    }
    public static void main(String args[]){
          aabbcb a =new aabbcb();
          int[] num ={1,2,3,1,2,3,4};
          System.out.println(a.abc(num));
    }
    
}

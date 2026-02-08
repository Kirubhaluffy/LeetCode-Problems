public class removeduplicate {
     int duplicate(int[] num){
            if(num.length==0){
                return 0;

            }
            int index =1;
            for(int i =1;i<num.length;i++){
                if(num[i]!=num[i-1]){
                    num[index]=num[i];
                    index++;
                }
            }
            return index;
            
        }
    public static void main(String args[]){
        removeduplicate r = new removeduplicate();
        int[] num = {1,1,2,2,3};
        int len= r.duplicate(num);
        for(int i=0;i<len;i++){
            System.out.print(num[i]+" ");
        }
       

    }
    
}

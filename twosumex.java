public class twosumex {
    void twosum(int []num,int Target){
        int left =0;
        int right= num.length-1;  
        int sum = 0;
        while(left<right){
            sum = num[left]+num[right];
            if(sum==Target){
                System.out.println("found"+num[left]+"+"+num[right]);
                return;
                

      }
      if(sum<Target){
        left++;
      }
      else{
        right--;
      }
    }
    System.out.println("not found");
}
    public static void main(String args[]){
        twosumex s = new twosumex();
        int[]num = {1,2,3,4,5,6};
         s.twosum(num,7);
        


    }
    
}

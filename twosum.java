public class twosum {
    void twosum(int[]num,int target){
        int left=0;
        int right=num.length-1;
        int sum=0;
        while(left<right){
            sum = num[left]+num[right];
            if(sum==target){
                System.out.println("found"+num[left]+" "+num[right]);
                return;
            }
            if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
        System.out.println("not found");
        


    }
    public static void main(String args[]){
       twosum t = new twosum();
       int[] num={2,3,4,1,4,5,};
       t.twosum(num, 7);
    }
    
}

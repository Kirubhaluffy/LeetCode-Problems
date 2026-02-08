public class reversestring {
    
    void reverse(String strs){
        int left =0;
        int right = strs.length()-1;
        char[] arr = strs.toCharArray();
        while(left<right){
            char c = arr[left];
            char s = arr[right];
            char temp = c;
            c =s;
            s =temp;
            arr[left]=c;
            arr[right]=s;
            
            left++;
            right--;
             


        }
        
           String s = new String(arr);
           System.out.print(s);
        
        

       
    }
    public static void main(String args[]){
        reversestring string = new reversestring();
        string.reverse("capegemini");

    }
    
}

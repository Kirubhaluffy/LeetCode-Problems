public class validpalind {
      boolean validpalindrim(String a){
        int left =0;
        int right = a.length()-1;
        while(left<right){
            char l = a.charAt(left);
            char r =a.charAt(right);
            if(!Character.isLetterOrDigit(l)){
                left++;
                continue;
                

            }
            if(!Character.isLetterOrDigit(r)){
            right--;
            continue;
            
            }

             if(Character.toLowerCase(l)!=Character.toLowerCase(r)){
            return false;

        }
        left++;
        right--;

        
        }
        return true;
       
        
    }
    public static void main(String args[]){
        validpalind v = new validpalind();
          if( v.validpalindrim("mad am")){
            System.out.println("madam");
          }
          else{
            System.out.print("not a palindrom");
          }
        
    }
    
}

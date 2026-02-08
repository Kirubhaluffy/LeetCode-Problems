public class movezero {
     void moveplaindrom(int[]num){
    int pos1=0;
    
    for(int i =0;i<num.length;i++){
        if(num[i]==0){
            
            continue;
        }
        else{
            num[pos1]=num[i];
            pos1++;
        }
    }
    while(pos1<num.length){
        num[pos1]=0;
        pos1++;
    }
}

    public static void main(String args[]){
        movezero m =new movezero();
        int[] arr ={1,2,0,0,5};
        m.moveplaindrom(arr);
          for (int x : arr) {
            System.out.print(x + " ");
        }

       

        }
    }
    
    


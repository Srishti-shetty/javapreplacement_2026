import java.util.Scanner;
class q7 {
    public static void main(String[] args){
        int n=10;
        int num=1;
        for(int i=1;i<=n;i++){
            
                System.out.print(num+" ");
                if(i%4==0)
                num+=8;
                else
                num+=4;
            
        }
    }
}
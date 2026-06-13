import java.util.Scanner;
class q5 {
    public static void main(String[] args){
        int n=100;
        for(int i=1;i*i<=n;i++){
            if(i%4!=0){
                System.out.print((i*i)+" ");
            }
        }
    }
}
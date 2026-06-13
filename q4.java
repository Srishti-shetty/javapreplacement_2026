import java.util.Scanner;
class q4 {
    public static void main(String[] args){
        int n=7;
        int term =1;
        int add =1;
        for(int i=1;i<=n;i++){
            System.out.print(term+" ");
            term=term+add;
            add++;
        }
    }
}
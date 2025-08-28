package function.src;

import java.util.Scanner;

public class primeno {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int n=var.nextInt();
        boolean ans=prime(n);
        System.out.println(ans);
    }
    static boolean prime(int n){
        if(n<=1){
            return false;
        }
        int c=2;
        while(c*c <= n){
            if(n%c==0) {
                return false;
            }
            c++;
        }
        return c*c > n;
    }
}

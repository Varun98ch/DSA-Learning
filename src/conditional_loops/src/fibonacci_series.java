package conditional_loops.src;

import java.util.Scanner;

public class fibonacci_series {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int n=var.nextInt();
        int a=0;
        int b=1;
        int count=0;
        System.out.println(a);
        System.out.println(b);
       while(count<=n){
           int temp=b;
           b=b+a;
           a=temp;
           count++;
           System.out.println(b);
       }

    }
}

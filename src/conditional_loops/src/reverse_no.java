package conditional_loops.src;

import java.util.Scanner;

public class reverse_no {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int n=var.nextInt();
        int output=0;
        while(n>0){
            int rem=n%10;
            n=n/10;
            output=output*10+rem;

        }
        System.out.println(output);
    }
}
package conditional_loops.src;

import java.util.Scanner;

public class counting_occurence {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int n=var.nextInt();
        int count=0;
        while(n>0){
            int rem=n%10;
            n=n/10;
            if(rem==3){
                count=count+1;
            }
        }
        System.out.println(count);
    }
}

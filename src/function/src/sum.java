package function.src;

import java.util.Scanner;

public class sum {
    public static void main(String[] args) {                         //return the value
        int ans =sum();
        System.out.println(ans);
    }
    static int sum(){
        Scanner var=new Scanner(System.in);
        System.out.println("enter no 1");
        int num1=var.nextInt();
        System.out.println("enter no 1");
        int num2=var.nextInt();
        int result=num1+num2;
        return result;
    }
}

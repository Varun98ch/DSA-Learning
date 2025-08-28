package conditional_loops.src;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int ans=0;
        while(true){
            System.out.println("enter the operator");
            char ch=var.next().trim().charAt(0);
            if(ch=='+'|| ch=='-'||ch=='*'||ch=='/'){
//                System.out.println("enter the operator");
//                char ch=var.next().trim().charAt(0);
                System.out.println("enter two no");
                int num1=var.nextInt();
                int num2=var.nextInt();
                if(ch=='+'){
                    ans=num1+num2;
                }
                if(ch=='-'){
                    ans=num1-num2;
                }
                if(ch=='*'){
                    ans=num1*num2;
                }
                if(ch=='/'){
                    if(num2!=0){
                    }
                    ans=num1/num2;
                }
                if(ch=='%'){
                    ans=num1/num2;
                }
            }
            else if(ch=='x' || ch=='X'){
                break;
            }
            else{
                System.out.println("invalid operator");
            }
            System.out.println(ans);
        }
    }
}
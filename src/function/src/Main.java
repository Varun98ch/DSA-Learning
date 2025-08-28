package function.src;////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//public class Main {
//    public static void main(String[] args) {
//
//    }
//    /*
//   return_type name () {
//         //body
//         return statement;
//    }
//     */
//}
//    anything static has to be in static


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        sum();
    }
    static void sum(){
        Scanner var=new Scanner(System.in);
        System.out.println("enter no 1");
        int num1=var.nextInt();
        System.out.println("enter no 1");
        int num2=var.nextInt();
        int result=num1+num2;
        System.out.println(result);

    }
}






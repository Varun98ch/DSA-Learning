package intro_java.src;//import java.util.Scanner;

//public class input {
//    public static void main(String[] args) {
//        System.out.println("enter the input");
//        Scanner input2= new Scanner(System.in);
//        int rollno=input2.nextInt();
//        System.out.println("it is being printed-"+rollno);
//
//        int a=10;
//            //identifier
//        //this is called the litterall
//        int b=234_000_000;
//        System.out.println(b);
//    }
//}

import java.util.Arrays;
import java.util.Scanner;

public class input {
    public static void main(String[] args) {
//        System.out.println("hello varun");
//        Scanner zero1=new Scanner(System.in);
//        System.out.println(zero1.next());
        Scanner input = new Scanner(System.in);
        String l = input.next();
        System.out.println(l);
        int n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int s = input.nextInt();
            arr[i] = s;
        }
    }
}
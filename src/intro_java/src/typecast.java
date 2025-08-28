package intro_java.src;//import java.util.Scanner;

import java.util.Scanner;

//
public class typecast {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        float name =input.nextFloat();    //float>int
        System.out.println(name);
    }
}

//import java.util.Scanner;
//
//public class typecast{
//    public static void main(String[] args) {
//        Scanner input=new Scanner(System.in);
//        //typecast
//        int num= (int)(67.49f);
//        System.out.println(num);
//    }
//}

//import java.util.Scanner;
//
//public class typecast{
//    public static void main(String[] args) {
//        Scanner input =new Scanner(System.in);
        //automatic type promotion in expressions
//        int a=257;
//        byte b= (byte)(a);   //257 % 256 = 1; as max value byte can store is 256 that is why this is being happend


//        byte a = 40;
//        byte b = 50;        //byte into byte is automatically incresing the storage value(2000)
//        byte c = 100;
//        int d= a*b/c;
//        System.out.println(d);

//        byte b=50;
//        b = b * 2;   //it can not be done as it has to be converted into int

//        int number='A';
//        System.out.println(number);

//        System.out.println(3*2345.4355f);
//        System.out.println(3*6);

//        byte b = 43;
//        char c = 'a';
//        short s = 1023;
//        int i = 5000;
//        float f = 5.65f;
//        double d = 0.1234;
//        double result = (f*b) + (i/c) - (d-s);
//        //float+int - double =double
//        System.out.println((f*b)+" " + (i/c) + " " + (d-s));
//        System.out.println(result);


//    }
//
//}
package intro_java.src;import java.util.Scanner;

public class stringinput {
    public static void main(String[] args) {
        Scanner var =new Scanner(System.in);
        System.out.println(var.next());
        int a=var.nextInt();
        var.nextLine();
        String b=var.nextLine();
        System.out.println(b);
    }
}


//import java.util.Scanner;
//
//public class stringinput{
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        String name=var.nextLine();
//        System.out.println(name);
//    }
//
//}

//import java.util.Scanner;
//
//public class stringinput{
//    public static void main(String[] args) {
//        Scanner input =new Scanner(System.in);
//        String name=input.next();
//        System.out.println(name);
//    }
//}
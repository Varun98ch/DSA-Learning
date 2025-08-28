package switch_statement.src;//import java.util.Scanner;

import java.util.Scanner;

//
////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        String fruit = var.next();
        switch (fruit) {
            case "mango":
                System.out.println("king");
                break;
            case "apple":
                System.out.println("good");
                break;
            case "banana":
                System.out.println("nice");
                break;
            default:
                System.out.println("invalid input");
        }
    }
}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        int days = var.nextInt();
//        switch (days) {
//            case 1 -> System.out.println("monday");
//            case 2 -> System.out.println("tuesday");
//            case 3 -> System.out.println("wednesday");
//            case 4 -> System.out.println("thrusday");
//        }
//
//    }
//}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        int days = var.nextInt();
//        switch (days) {
//            case 1 :
//            case 2 :
//            case 3 :
//            case 4 :
//            case 5 :
//                System.out.println("weekdays");
//                break;
//            case 6:
//            case 7:
//                System.out.println("weekdays");
//                break;
//        }
//
//    }
//}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        int days = var.nextInt();
//        switch (days) {
//            case 1, 2, 3,4,5-> System.out.println("weekdays");
//            case 6, 7 -> System.out.println("weekdays");
//        }
//
//    }
//}


//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        int nameno=var.nextInt();
//        String dep=var.next();
//        switch(nameno){
//            case 1:
//            System.out.println("varun");
//            break;
//            case 2:
//                System.out.println("rahul");
//                break;
//            case 3:
//                System.out.println("coppied");
//                switch(dep){
//                    case "hello":
//                        System.out.println("how are you");
//                    case "name":
//                        System.out.println("you name first");
//                }
//                break;
//            default:
//                System.out.println("invalid");
//        }
//    }
//}
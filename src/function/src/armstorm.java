import java.util.Scanner;

//package function.src;//import java.util.Scanner;
//
//import java.util.Scanner;
//
////
public class armstorm{
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        int n=var.nextInt();
        boolean ans=armstorm(n);
        System.out.println(ans);
    }
    static boolean armstorm(int n){
        int output=0;
        int orig=n;
        while(n>0){
            int rev=n%10;
            n=n/10;
            output=output+rev*rev*rev;
        }
        return orig==output;
    }
}




//import java.util.Scanner;
//
//public class armstorm {
//    public static void main(String[] args) {
//        Scanner var=new Scanner(System.in);
//        for(int i=100;i<1000;i++){
//            if(armstorm(i)){
//                System.out.println(i+" ");
//            }
//        }
//    }
//    static boolean armstorm(int n){
//        int output=0;
//        int orig=n;
//        while(n>0){
//            int rev=n%10;
//            n=n/10;
//            output=output+rev*rev*rev;
//        }
//        return orig==output;
//    }
//}
//package recursion_kk;
//
//public class fibonacci {
//    public static void main(String[] args) {
//        print(1);
//    }
//    static void print(int n){
//        if(n==5){
//            System.out.println(5);
//            return ;
//        }
//        System.out.println(n);
//        print(n+1);
//        this is tail recursion ( as there is a function call in the last)
//    }
//}

package recursion_playlist_kk.IntroRecc01;

public class fibonacci {
    public static void main(String[] args) {
        System.out.println(fibo(7));
    }
    static int fibo(int n){
        if(n<2){
            return n;
        }
        return fibo(n-1)+fibo(n-2);
    }
}

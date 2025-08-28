package recursion_playlist_kk.Level1Ques;

import java.util.Scanner;

public class palandrome {
    public static void main(String[] args) {
       System.out.println(plain(131));

     }
    static boolean plain(int n){
        return n==rev(n);
    }
    static int rev(int n){
//        digits basically it is total number of digits
        int digits=(int)(Math.log10(n))+1;
//        and now ths os an heloer function
        return helper(n,digits);
    }
    private static int helper(int n,int digits){
        if(n%10==0){
//            this step tells that if a number is a one digits number then return it itself
            return n;
        }
        int rem=n%10;
        return rem*(int)(Math.pow(10,digits-1)) + helper(n/10,digits);
    }
}
